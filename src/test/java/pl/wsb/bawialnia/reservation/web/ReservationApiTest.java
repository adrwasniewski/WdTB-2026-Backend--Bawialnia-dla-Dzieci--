package pl.wsb.bawialnia.reservation.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:lab05_api;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1",
        "spring.h2.console.enabled=false",
        "spring.jpa.show-sql=false"
})
@AutoConfigureMockMvc
@Transactional
class ReservationApiTest {
    private static final String API = "/api/reservations";
    private static final DateTimeFormatter TIME = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private final MockMvc mvc;

    @Autowired
    ReservationApiTest(MockMvc mvc) {
        this.mvc = mvc;
    }

    private static String request(long customer, long room, long offer, int children, LocalDateTime start) {
        return """
                {
                  "customerId": %d, "playRoomId": %d, "offerId": %d,
                  "childrenCount": %d, "startsAt": "%s"
                }
                """.formatted(customer, room, offer, children, TIME.format(start));
    }

    private static LocalDateTime nextVisit() {
        return LocalDate.now().plusDays(7).atTime(12, 0);
    }

    @Test
    void listsReservationsInIdOrderWithoutExposingEntities() throws Exception {
        mvc.perform(get(API))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[2].id").value(3))
                .andExpect(jsonPath("$[0].customer").doesNotExist())
                .andExpect(jsonPath("$[0].extras").doesNotExist());
    }

    @Test
    void readsDetailsById() throws Exception {
        mvc.perform(get(API + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.childrenCount").value(8))
                .andExpect(jsonPath("$.status").value("NEW"))
                .andExpect(jsonPath("$.roomName").isNotEmpty())
                .andExpect(jsonPath("$.offerName").isNotEmpty())
                .andExpect(jsonPath("$.customer").doesNotExist());
    }

    @Test
    void reportsAllRoomsIncludingTheEmptyRoom() throws Exception {
        mvc.perform(get(API + "/room-load"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].roomId").value(1))
                .andExpect(jsonPath("$[0].roomName").isNotEmpty())
                .andExpect(jsonPath("$[0].reservationCount").value(2))
                .andExpect(jsonPath("$[0].childrenCount").value(20))
                .andExpect(jsonPath("$[1].roomId").value(2))
                .andExpect(jsonPath("$[1].reservationCount").value(1))
                .andExpect(jsonPath("$[1].childrenCount").value(6))
                .andExpect(jsonPath("$[2].roomId").value(3))
                .andExpect(jsonPath("$[2].reservationCount").value(0))
                .andExpect(jsonPath("$[2].childrenCount").value(0));
    }

    @Test
    void createsReservationWithDurationFromOfferAndUpdatesReport() throws Exception {
        var start = nextVisit();
        mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                        .content(request(2, 1, 2, 4, start)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.childrenCount").value(4))
                .andExpect(jsonPath("$.status").value("NEW"))
                .andExpect(jsonPath("$.startsAt").value(TIME.format(start)))
                .andExpect(jsonPath("$.endsAt").value(TIME.format(start.plusHours(2))));

        mvc.perform(get(API + "/room-load"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].roomId").value(1))
                .andExpect(jsonPath("$[0].reservationCount").value(3))
                .andExpect(jsonPath("$[0].childrenCount").value(24));
    }

    @Test
    void rejectsZeroChildren() throws Exception {
        mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                        .content(request(2, 1, 2, 0, nextVisit())))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsPastStart() throws Exception {
        mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                        .content(request(2, 1, 2, 4, LocalDateTime.now().minusDays(1))))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsProblemForMissingReservation() throws Exception {
        mvc.perform(get(API + "/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").isNotEmpty())
                .andExpect(jsonPath("$.detail").isNotEmpty());
    }

    @Test
    void returnsProblemForMissingRoom() throws Exception {
        mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                        .content(request(2, 999999, 2, 4, nextVisit())))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").isNotEmpty());
    }

    @Test
    void rejectsExcessChildrenWithoutSaving() throws Exception {
        mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                        .content(request(2, 1, 2, 16, nextVisit())))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.title").isNotEmpty())
                .andExpect(jsonPath("$.detail").isNotEmpty());
        mvc.perform(get(API))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));
    }

    @Test
    void allowsExactlyTheRoomCapacity() throws Exception {
        mvc.perform(post(API).contentType(MediaType.APPLICATION_JSON)
                        .content(request(2, 1, 2, 15, nextVisit())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.childrenCount").value(15));
    }
}

package pl.wsb.bawialnia.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.bawialnia.reservation.entity.Reservation;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Sql("/sql/p1.sql")
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @DisplayName("P1 Rezerwacje klienta według numeru telefonu i terminu")
    void p1ReservationsOfCustomerByPhone() {
        List<Reservation> found =
                reservations.findByCustomer_PhoneOrderByPeriod_StartsAtAsc("600100200");

        assertThat(found).hasSize(2);

        assertThat(found)
                .extracting(reservation -> reservation.getPeriod().getStartsAt())
                .containsExactly(
                        LocalDateTime.of(2026, 11, 13, 10, 0),
                        LocalDateTime.of(2026, 11, 14, 10, 0)
                );

        assertThat(
                reservations.findByCustomer_PhoneOrderByPeriod_StartsAtAsc("000000000")
        ).isEmpty();
    }
}
package pl.wsb.bawialnia.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.bawialnia.room.repository.PlayRoomRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;

@DataJpaTest
class P3ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private PlayRoomRepository playRoomRepository;

    @Test
    @DisplayName("P3 - liczba rezerwacji i dzieci w salach")
    void p3ReservationStatistics() {
        List<RoomStatistics> result =
                reservationRepository.summarizeReservationsByRoom();

        assertThat(result)
                .extracting(
                        RoomStatistics::getRoomId,
                        RoomStatistics::getReservationCount,
                        RoomStatistics::getChildrenCount
                )
                .containsExactly(
                        tuple(1L, 2L, 20L),
                        tuple(2L, 1L, 6L),
                        tuple(3L, 0L, 0L)
                );

        for (RoomStatistics room : result) {
            String nameFromDatabase = playRoomRepository
                    .findById(room.getRoomId())
                    .orElseThrow()
                    .getName();

            assertThat(room.getRoomName()).isEqualTo(nameFromDatabase);
        }
    }

}
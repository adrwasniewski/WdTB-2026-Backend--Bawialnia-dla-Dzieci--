package pl.wsb.bawialnia.offer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.bawialnia.offer.entity.Offer;
import pl.wsb.bawialnia.reservation.entity.ReservationStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Sql("/sql/p2.sql")
class P2OfferRepositoryTest {

    @Autowired
    private OfferRepository offers;

    @Test
    @DisplayName("P2 Oferty z rezerwacjami o podanym statusie")
    void p2OffersWithReservationStatus() {
        List<Offer> confirmed =
                offers.findOffersWithReservationStatus(ReservationStatus.CONFIRMED);

        assertThat(confirmed)
                .extracting(Offer::getId)
                .containsExactly(3L);
        List<Offer> newReservations =
                offers.findOffersWithReservationStatus(ReservationStatus.NEW);

        assertThat(newReservations)
                .extracting(Offer::getId)
                .containsExactly(2L);
    }
}
package pl.wsb.bawialnia.offer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.bawialnia.offer.entity.Offer;
import pl.wsb.bawialnia.reservation.entity.ReservationStatus;

import java.util.List;

public interface OfferRepository extends JpaRepository<Offer, Long> {

    @Query("""
            select distinct offer
            from Reservation reservation
            join reservation.offer offer
            where reservation.status = :status
            """)
    List<Offer> findOffersWithReservationStatus(
            @Param("status") ReservationStatus status
    );
}
package pl.wsb.bawialnia.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bawialnia.reservation.entity.Reservation;

import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByPlayRoom_Name(String name);

    List<Reservation> findByCustomer_PhoneOrderByPeriod_StartsAtAsc(String phone);

    @Query("""
        select room.id as roomId,
               room.name as roomName,
               count(reservation) as reservationCount,
               coalesce(sum(reservation.childrenCount), 0L) as childrenCount
        from PlayRoom room
        left join room.reservations reservation
        group by room.id, room.name
        order by coalesce(sum(reservation.childrenCount), 0L) desc, room.id asc
        """)
    List<RoomStatistics> summarizeReservationsByRoom();

}
package pl.wsb.bawialnia.reservation.repository;

public interface RoomStatistics {

    Long getRoomId();

    String getRoomName();

    Long getReservationCount();

    Long getChildrenCount();
}
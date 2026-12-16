package pl.wsb.bawialnia.reservation.dto;

import pl.wsb.bawialnia.reservation.repository.RoomStatistics;

public class RoomLoadDTO {
    private final Long roomId;
    private final String roomName;
    private final long reservationCount;
    private final long childrenCount;

    public RoomLoadDTO(Long roomId, String roomName, long reservationCount, long childrenCount) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.reservationCount = reservationCount;
        this.childrenCount = childrenCount;
    }

    public static RoomLoadDTO from(RoomStatistics row) {
        return new RoomLoadDTO(row.getRoomId(), row.getRoomName(),
                row.getReservationCount(), row.getChildrenCount());
    }

    public Long getRoomId() { return roomId; }
    public String getRoomName() { return roomName; }
    public long getReservationCount() { return reservationCount; }
    public long getChildrenCount() { return childrenCount; }
}

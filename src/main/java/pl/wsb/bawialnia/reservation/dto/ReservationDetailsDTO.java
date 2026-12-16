package pl.wsb.bawialnia.reservation.dto;

import pl.wsb.bawialnia.reservation.entity.Reservation;

import java.time.LocalDateTime;

public class ReservationDetailsDTO {
    private final Long id;
    private final int childrenCount;
    private final String status;
    private final LocalDateTime startsAt;
    private final LocalDateTime endsAt;
    private final String roomName;
    private final String offerName;

    public ReservationDetailsDTO(
            Long id,
            int childrenCount,
            String status,
            LocalDateTime startsAt,
            LocalDateTime endsAt,
            String roomName,
            String offerName) {
        this.id = id;
        this.childrenCount = childrenCount;
        this.status = status;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.roomName = roomName;
        this.offerName = offerName;
    }

    public static ReservationDetailsDTO from(Reservation r) {
        return new ReservationDetailsDTO(
                r.getId(), r.getChildrenCount(), r.getStatus().name(),
                r.getPeriod().getStartsAt(), r.getPeriod().getEndsAt(),
                r.getPlayRoom().getName(), r.getOffer().getName());
    }

    public Long getId() { return id; }
    public int getChildrenCount() { return childrenCount; }
    public String getStatus() { return status; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public LocalDateTime getEndsAt() { return endsAt; }
    public String getRoomName() { return roomName; }
    public String getOfferName() { return offerName; }
}

package pl.wsb.bawialnia.reservation.dto;

import pl.wsb.bawialnia.reservation.entity.Reservation;

import java.time.LocalDateTime;

public class ReservationSummaryDTO {
    private final Long id;
    private final int childrenCount;
    private final String status;
    private final LocalDateTime startsAt;
    private final LocalDateTime endsAt;

    public ReservationSummaryDTO(
            Long id,
            int childrenCount,
            String status,
            LocalDateTime startsAt,
            LocalDateTime endsAt) {
        this.id = id;
        this.childrenCount = childrenCount;
        this.status = status;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
    }

    public static ReservationSummaryDTO from(Reservation r) {
        return new ReservationSummaryDTO(
                r.getId(), r.getChildrenCount(), r.getStatus().name(),
                r.getPeriod().getStartsAt(), r.getPeriod().getEndsAt());
    }

    public Long getId() { return id; }
    public int getChildrenCount() { return childrenCount; }
    public String getStatus() { return status; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public LocalDateTime getEndsAt() { return endsAt; }
}

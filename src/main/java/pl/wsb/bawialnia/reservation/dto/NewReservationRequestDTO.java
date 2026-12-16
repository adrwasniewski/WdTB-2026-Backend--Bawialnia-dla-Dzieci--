package pl.wsb.bawialnia.reservation.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public class NewReservationRequestDTO {
    @NotNull @Positive
    private Long customerId;
    @NotNull @Positive
    private Long playRoomId;
    @NotNull @Positive
    private Long offerId;
    @NotNull @Positive
    private Integer childrenCount;
    @NotNull @Future
    private LocalDateTime startsAt;

    public NewReservationRequestDTO() {}

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getPlayRoomId() { return playRoomId; }
    public void setPlayRoomId(Long playRoomId) { this.playRoomId = playRoomId; }
    public Long getOfferId() { return offerId; }
    public void setOfferId(Long offerId) { this.offerId = offerId; }
    public Integer getChildrenCount() { return childrenCount; }
    public void setChildrenCount(Integer value) { this.childrenCount = value; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public void setStartsAt(LocalDateTime startsAt) { this.startsAt = startsAt; }
}

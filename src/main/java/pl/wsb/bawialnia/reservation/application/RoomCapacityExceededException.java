package pl.wsb.bawialnia.reservation.application;

public class RoomCapacityExceededException extends RuntimeException {
    public RoomCapacityExceededException(int capacity) {
        super("Room capacity exceeded. Maximum number of children: " + capacity);
    }
}

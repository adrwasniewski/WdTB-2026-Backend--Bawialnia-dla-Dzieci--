package pl.wsb.bawialnia.reservation.application;

public class RelatedResourceNotFoundException extends RuntimeException {
    public RelatedResourceNotFoundException(String kind, Long id) {
        super(kind + " with id " + id + " was not found.");
    }
}

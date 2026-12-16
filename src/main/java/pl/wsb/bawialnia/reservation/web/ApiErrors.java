package pl.wsb.bawialnia.reservation.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.bawialnia.reservation.application.RelatedResourceNotFoundException;
import pl.wsb.bawialnia.reservation.application.ReservationNotFoundException;
import pl.wsb.bawialnia.reservation.application.RoomCapacityExceededException;

@RestControllerAdvice
public class ApiErrors {
    @ExceptionHandler(ReservationNotFoundException.class)
    public ProblemDetail reservationNotFound(ReservationNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(RelatedResourceNotFoundException.class)
    public ProblemDetail relatedNotFound(RelatedResourceNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(RoomCapacityExceededException.class)
    public ProblemDetail capacity(RoomCapacityExceededException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}

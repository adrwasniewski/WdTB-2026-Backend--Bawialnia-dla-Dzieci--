package pl.wsb.bawialnia.reservation.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.bawialnia.reservation.application.ReservationService;
import pl.wsb.bawialnia.reservation.dto.NewReservationRequestDTO;
import pl.wsb.bawialnia.reservation.dto.ReservationSummaryDTO;

import org.springframework.web.bind.annotation.PathVariable;
import pl.wsb.bawialnia.reservation.dto.ReservationDetailsDTO;
import pl.wsb.bawialnia.reservation.dto.RoomLoadDTO;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @GetMapping
    public List<ReservationSummaryDTO> all() {
        return service.all();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationSummaryDTO create(@Valid @RequestBody NewReservationRequestDTO request) {
        return service.create(request);
    }

    @GetMapping("/{id}")
    public ReservationDetailsDTO byId(@PathVariable("id") Long id) {
        return service.byId(id);
    }

    @GetMapping("/room-load")
    public List<RoomLoadDTO> roomLoad() {
        return service.roomLoad();
    }
}

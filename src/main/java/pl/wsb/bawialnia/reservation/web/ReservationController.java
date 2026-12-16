package pl.wsb.bawialnia.reservation.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.bawialnia.reservation.application.ReservationService;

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

    // A - lista i tworzenie

    @GetMapping("/{id}")
    public ReservationDetailsDTO byId(@PathVariable("id") Long id) {
        return service.byId(id);
    }

    @GetMapping("/room-load")
    public List<RoomLoadDTO> roomLoad() {
        return service.roomLoad();
    }
}

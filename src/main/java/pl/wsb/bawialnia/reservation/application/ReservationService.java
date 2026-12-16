package pl.wsb.bawialnia.reservation.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.bawialnia.reservation.repository.ReservationRepository;

import pl.wsb.bawialnia.reservation.dto.ReservationDetailsDTO;
import pl.wsb.bawialnia.reservation.dto.RoomLoadDTO;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReservationService {
    private final ReservationRepository reservations;

    public ReservationService(ReservationRepository reservations) {
        this.reservations = reservations;
    }

    // A - lista i tworzenie

    public ReservationDetailsDTO byId(Long id) {
        var reservation = reservations.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));
        return ReservationDetailsDTO.from(reservation);
    }

    public List<RoomLoadDTO> roomLoad() {
        return reservations.summarizeReservationsByRoom().stream()
                .map(RoomLoadDTO::from)
                .toList();
    }
}

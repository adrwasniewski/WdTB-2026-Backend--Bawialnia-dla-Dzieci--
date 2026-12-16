package pl.wsb.bawialnia.reservation.application;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.bawialnia.customer.repository.CustomerRepository;
import pl.wsb.bawialnia.offer.repository.OfferRepository;
import pl.wsb.bawialnia.reservation.dto.NewReservationRequestDTO;
import pl.wsb.bawialnia.reservation.dto.ReservationSummaryDTO;
import pl.wsb.bawialnia.reservation.entity.Reservation;
import pl.wsb.bawialnia.reservation.entity.ReservationPeriod;
import pl.wsb.bawialnia.reservation.entity.ReservationStatus;
import pl.wsb.bawialnia.reservation.repository.ReservationRepository;
import pl.wsb.bawialnia.room.repository.PlayRoomRepository;

import pl.wsb.bawialnia.reservation.dto.ReservationDetailsDTO;
import pl.wsb.bawialnia.reservation.dto.RoomLoadDTO;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReservationService {
    private final ReservationRepository reservations;
    private final CustomerRepository customers;
    private final PlayRoomRepository rooms;
    private final OfferRepository offers;

    public ReservationService(ReservationRepository reservations,
                              CustomerRepository customers,
                              PlayRoomRepository rooms,
                              OfferRepository offers) {
        this.reservations = reservations;
        this.customers = customers;
        this.rooms = rooms;
        this.offers = offers;
    }

    public List<ReservationSummaryDTO> all() {
        return reservations.findAll(Sort.by("id")).stream()
                .map(ReservationSummaryDTO::from)
                .toList();
    }

    @Transactional
    public ReservationSummaryDTO create(NewReservationRequestDTO request) {
        var customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new RelatedResourceNotFoundException(
                        "Customer", request.getCustomerId()));
        var room = rooms.findById(request.getPlayRoomId())
                .orElseThrow(() -> new RelatedResourceNotFoundException(
                        "PlayRoom", request.getPlayRoomId()));
        var offer = offers.findById(request.getOfferId())
                .orElseThrow(() -> new RelatedResourceNotFoundException(
                        "Offer", request.getOfferId()));

        if (request.getChildrenCount() > room.getCapacity()) {
            throw new RoomCapacityExceededException(room.getCapacity());
        }

        var start = request.getStartsAt();
        var period = new ReservationPeriod(start, start.plusMinutes(offer.getDurationMinutes()));
        var reservation = new Reservation(customer.getFullName(), request.getChildrenCount(),
                ReservationStatus.NEW, period, room, offer, customer);
        return ReservationSummaryDTO.from(reservations.save(reservation));
    }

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

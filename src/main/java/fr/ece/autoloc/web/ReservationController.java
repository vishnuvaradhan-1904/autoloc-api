package fr.ece.autoloc.web;

import fr.ece.autoloc.domain.Reservation;
import fr.ece.autoloc.repository.ReservationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationRepository reservationRepository;

    public ReservationController(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @GetMapping
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    @PostMapping
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationRepository.save(reservation);
    }
}

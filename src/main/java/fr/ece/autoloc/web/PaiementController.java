package fr.ece.autoloc.web;

import fr.ece.autoloc.domain.Paiement;
import fr.ece.autoloc.repository.PaiementRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    private final PaiementRepository paiementRepository;

    public PaiementController(PaiementRepository paiementRepository) {
        this.paiementRepository = paiementRepository;
    }

    @GetMapping
    public List<Paiement> getAll() {
        return paiementRepository.findAll();
    }

    @PostMapping
    public Paiement create(@RequestBody Paiement paiement) {
        return paiementRepository.save(paiement);
    }
}

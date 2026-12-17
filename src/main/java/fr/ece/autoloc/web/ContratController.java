package fr.ece.autoloc.web;

import fr.ece.autoloc.domain.Contrat;
import fr.ece.autoloc.repository.ContratRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
public class ContratController {

    private final ContratRepository contratRepository;

    public ContratController(ContratRepository contratRepository) {
        this.contratRepository = contratRepository;
    }

    @GetMapping
    public List<Contrat> getAll() {
        return contratRepository.findAll();
    }

    @PostMapping
    public Contrat create(@RequestBody Contrat contrat) {
        return contratRepository.save(contrat);
    }
}
package fr.ece.autoloc.web;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.repository.AgenceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
public class AgenceController {

    private final AgenceRepository agenceRepository;

    public AgenceController(AgenceRepository agenceRepository) {
        this.agenceRepository = agenceRepository;
    }

    @GetMapping
    public List<Agence> getAll() {
        return agenceRepository.findAll();
    }

    @PostMapping
    public Agence create(@RequestBody Agence agence) {
        return agenceRepository.save(agence);
    }
}
package fr.ece.autoloc.web;

import fr.ece.autoloc.domain.Equipement;
import fr.ece.autoloc.repository.EquipementRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
public class EquipementController {

    private final EquipementRepository equipementRepository;

    public EquipementController(EquipementRepository equipementRepository) {
        this.equipementRepository = equipementRepository;
    }

    @GetMapping
    public List<Equipement> getAll() {
        return equipementRepository.findAll();
    }

    @PostMapping
    public Equipement create(@RequestBody Equipement equipement) {
        return equipementRepository.save(equipement);
    }
}
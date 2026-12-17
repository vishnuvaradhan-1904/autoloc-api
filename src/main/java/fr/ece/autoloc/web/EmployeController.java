package fr.ece.autoloc.web;

import fr.ece.autoloc.domain.Employe;
import fr.ece.autoloc.repository.EmployeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    private final EmployeRepository employeRepository;

    public EmployeController(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @GetMapping
    public List<Employe> getAll() {
        return employeRepository.findAll();
    }

    @PostMapping
    public Employe create(@RequestBody Employe employe) {
        return employeRepository.save(employe);
    }
}

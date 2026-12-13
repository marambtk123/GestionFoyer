package tn.esprim.gestionfoyer.Controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.Services.IEtudiantService;
import tn.esprim.gestionfoyer.dto.EtudiantRequestDto;
import tn.esprim.gestionfoyer.dto.EtudiantResponseDto;
import tn.esprim.gestionfoyer.entities.Etudiant;

import java.util.List;

@RestController
@RequestMapping("/etudiant")
public class EtudiantRestController {

    @Autowired
    private IEtudiantService etudiantService;

    @GetMapping("/retrieve-all-etudiants")
    public List<Etudiant> getEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }

    @GetMapping("/retrieve-etudiant/{etudiant-id}")
    public EtudiantResponseDto retrieveEtudiant(@PathVariable("etudiant-id") Long
                                                        etudiantId) {
        return etudiantService.retrieveEtudiant(etudiantId);
    }
    @PostMapping("/add-etudiant")
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantResponseDto addEtudiant(@Valid @RequestBody EtudiantRequestDto
                                                   dto) {
        return etudiantService.addEtudiant(dto);
    }




    @DeleteMapping("/remove-etudiant/{etudiant-id}")
    public void removeEtudiant(@PathVariable("etudiant-id") Long etudiantId) {
        etudiantService.removeEtudiant(etudiantId);
    }

    @PutMapping("/modify-etudiant")
    public Etudiant modifyEtudiant(@RequestBody Etudiant e) {
        return etudiantService.modifyEtudiant(e);
    }
}
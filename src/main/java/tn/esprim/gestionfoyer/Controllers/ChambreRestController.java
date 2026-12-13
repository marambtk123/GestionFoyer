package tn.esprim.gestionfoyer.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.Services.IChamberService;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.TypeChambre;

import java.util.List;

@RestController
@RequestMapping("/chambre")
public class ChambreRestController {
    @Autowired
    private IChamberService chamberService;

    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getChamberes() {
        List<Chambre> listChambres = chamberService.retrieveAllChambers();
        return listChambres;
    }

    @GetMapping("/retrieve-chambre/{chambre-id}")
    public Chambre retriveChambre(@PathVariable("chambre-id") Long chId) {
        Chambre chambre = chamberService.retrieveChambre(chId);
        return chambre;
    }

    @PostMapping("/add-chambre")
    public Chambre addChambre(@RequestBody Chambre c) {
        Chambre chambre = chamberService.addChambre(c);
        return chambre;
    }

    @DeleteMapping("/remove-chambre/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long chId) {
        chamberService.removechambre(chId);
    }

    @PutMapping("/modify-chambre")
    public Chambre modifyChambre(@RequestBody Chambre c) {

        Chambre chambre = chamberService.modifyChambre(c);
        return chambre;

    }

    @GetMapping("/getChambresParNomUniversite/{nomUniv}")
    public List<Chambre> getChambresParNomUniversite(
            @PathVariable("nomUniv") String nomUniversite) {

        return chamberService.getChambresParNomUniversite(nomUniversite);
    }



// Service 4 : Afficher les chambres non reservees

    @GetMapping("/chambres-non-reservees")
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            @RequestParam("nomUniversite") String nomUniversite,
            @RequestParam("type") TypeChambre type) {

        return chamberService
                .getChambresNonReserveParNomUniversiteEtTypeChambre(
                        nomUniversite, type);
    }




}



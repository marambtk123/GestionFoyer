package tn.esprim.gestionfoyer.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;
import java.time.LocalDate;
import java.util.Date;
import tn.esprim.gestionfoyer.entities.TypeChambre;

import java.util.List;
@Service

public class ChambreServiceimpl implements IChamberService{
    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite){
        return chambreRepository.trouverChambreParNomUniversite(nomUniversite);
    }
    @Autowired
    private ChambreRepository chambreRepository;

    @Override
    public Chambre save(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> retrieveAllChambers() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retrieveChambre(long chambreId) {
        return chambreRepository.findById(chambreId).orElse(null);
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removechambre(long chambreId) {
        chambreRepository.deleteById(chambreId);
    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {

        Chambre chambreExistante = chambreRepository
                .findById(chambre.getIdChambre())
                .orElseThrow(() -> new RuntimeException(
                        "Chambre introuvable : " + chambre.getIdChambre()));

        chambreExistante.setNumeroChambre(chambre.getNumeroChambre());
        chambreExistante.setTypeC(chambre.getTypeC());

        return chambreRepository.save(chambreExistante);
    }

    // Service 4
    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            String nomUniversite, TypeChambre type) {

        LocalDate date = LocalDate.now();

        int debut = date.getMonthValue() >= 9
                ? date.getYear()
                : date.getYear() - 1;

        Date anneeUniversitaire = java.sql.Date.valueOf(
                LocalDate.of(debut, 9, 1));

        return chambreRepository.getChambresNonReservees(
                nomUniversite, type, anneeUniversitaire);
    }




}



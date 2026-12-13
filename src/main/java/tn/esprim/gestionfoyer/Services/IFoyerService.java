package tn.esprim.gestionfoyer.Services;

import tn.esprim.gestionfoyer.entities.Foyer;

import java.util.List;

public interface IFoyerService {

    List<Foyer> retrieveAllFoyers();

    Foyer retrieveFoyer(Long foyerId);

    Foyer addFoyer(Foyer f);

    void removeFoyer(Long foyerId);

    Foyer modifyFoyer(Foyer foyer);

    Foyer ajouterFoyerEtAffecterUniversite(Foyer foyer, Long idUniversite);
}
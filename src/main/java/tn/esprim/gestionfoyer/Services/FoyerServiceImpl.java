package tn.esprim.gestionfoyer.Services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprim.gestionfoyer.entities.Foyer;
import tn.esprim.gestionfoyer.entities.Universite;
import tn.esprim.gestionfoyer.repositories.FoyerRepository;
import tn.esprim.gestionfoyer.repositories.UniversiteRepository;

import java.util.List;

@Service
public class FoyerServiceImpl implements IFoyerService {

    @Autowired
    private FoyerRepository foyerRepository;
    @Autowired
    private UniversiteRepository universiteRepository;

    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer retrieveFoyer(Long foyerId) {
        return foyerRepository.findById(foyerId).orElse(null);
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public void removeFoyer(Long foyerId) {
        foyerRepository.deleteById(foyerId);
    }

    @Override
    public Foyer modifyFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    @Transactional
    public Foyer ajouterFoyerEtAffecterUniversite(Foyer foyer , Long idUniversite){
        Universite universite= universiteRepository.findById(idUniversite)
                .orElseThrow(() -> new IllegalStateException("université introuvable avec l'ID : " + idUniversite));
        if (universite.getFoyer() != null)
            throw new IllegalStateException("l'université" +idUniversite +"est deja associée a un foyer ");
        if (foyer.getBlocs() != null) {
            foyer.getBlocs().forEach(bloc -> bloc.setFoyer(foyer));
        }
        Foyer savedFoyer = foyerRepository.save(foyer);   //  on ajoute le foyer
        universite.setFoyer(savedFoyer);                  //  on l'affecte à l'université
        universiteRepository.save(universite);

        return savedFoyer;
    }



    }


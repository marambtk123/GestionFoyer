package tn.esprim.gestionfoyer.Services;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprim.gestionfoyer.entities.Bloc;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;

import java.util.HashSet;
import java.util.List;
@Slf4j
@Service
@AllArgsConstructor
public class BlocServiceImpl implements IBlocService {

    private BlocRepository blocRepository;
    private ChambreRepository chambreRepository;

    @Override
    public List<Bloc> retrieveAllBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc retrieveBloc(Long blocId) {
        return blocRepository.findById(blocId)
                .orElse(null); // ou lancer une exception personnalisée
    }

    @Override
    public Bloc addBloc(Bloc b) {
        return blocRepository.save(b);
    }

    @Override
    public void removeBloc(Long blocId) {
        blocRepository.deleteById(blocId);
    }

    @Override
    public Bloc modifyBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Transactional
    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new EntityNotFoundException("Bloc introuvable : " + idBloc));

        List<Chambre> chambres = chambreRepository.findAllByNumeroChambreIn(numChambre);

        if (chambres.size() != new HashSet<>(numChambre).size()) {
            throw new IllegalStateException("une ou plusieurs chambres sont introuvables");
        }
        for (Chambre chambre : chambres) {
            if (chambre.getBloc() !=null && ! chambre.getBloc().getIdBloc().equals(idBloc))
                throw new IllegalStateException("la chmabre"+ chambre.getNumeroChambre()+
                        "est déjà affectée à une autre bloc");
        }
        for (Chambre chambre : chambres) {
            chambre.setBloc(bloc);
        }
        return bloc;
    }
    @Scheduled(cron = "*/15 * * * * *")
    @Transactional(readOnly = true)
    public void listeChambresParBloc() {
        List<Bloc> blocs = blocRepository.findAll();
        if (!blocs.isEmpty()) {
            for (Bloc bloc : blocs) {
                log.info("Bloc => " + bloc.getNomBloc() + " ayant une capacité: "
                        + bloc.getCapaciteBloc());
                if (bloc.getChambres() == null || bloc.getChambres().isEmpty()) {
                    log.info("Pas de chambre disponible dans ce bloc");
                } else {
                    log.info("La liste des chambres pour ce bloc:");
                    bloc.getChambres().forEach(chambre ->
                            log.info("NumChambre: " + chambre.getNumeroChambre()
                                    + " type: " + chambre.getTypeC()));
                }
                log.info("*****************************");
            }
        } else {
            log.info("Aucun bloc enregistré dans la base de données");
        }
    }

}
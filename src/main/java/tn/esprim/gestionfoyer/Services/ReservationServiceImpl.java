
package tn.esprim.gestionfoyer.Services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprim.gestionfoyer.entities.*;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;
import tn.esprim.gestionfoyer.repositories.EtudiantRepository;
import tn.esprim.gestionfoyer.repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private ReservationRepository reservationRepository;
    private BlocRepository blocRepository;
    private EtudiantRepository etudiantRepository;
    private ChambreRepository chambreRepository;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(String reservationId) {
        return reservationRepository.findById(reservationId)
                .orElse(null);
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void removeReservation(String reservationId) {
        reservationRepository.deleteById(reservationId);
    }

    @Override
    public Reservation modifyReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public Reservation ajouterReservation(Long idBloc, Long cinEtudiant) {

        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Bloc introuvable : " + idBloc));

        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);

        if (etudiant == null) {
            throw new IllegalArgumentException(
                    "Etudiant introuvable : " + cinEtudiant);
        }

        final Date anneeUniversitaire =
                calculerAnneUniversitaire(LocalDate.now());

        for (Chambre c : bloc.getChambres()) {
            for (Reservation r : c.getReservations()) {
                if (r.getEtudiants().contains(etudiant)
                        && anneeUniversitaire.equals(
                        r.getAnneeUniversitaire())) {

                    throw new RuntimeException(
                            "L'etudiant a deja une reservation "
                                    + "dans ce bloc pour cette annee universitaire");
                }
            }
        }

        Chambre chambreDisponible = bloc.getChambres().stream()
                .filter(c -> nbReservations(c, anneeUniversitaire)
                        < capacite(c.getTypeC()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucune chambre disponible dans ce bloc"));

        Reservation reservation = new Reservation();

        reservation.setIdReservation(
                chambreDisponible.getNumeroChambre()
                        + "-" + bloc.getNomBloc()
                        + "-" + anneeUniversitaire
                        + "-" + cinEtudiant);

        reservation.setAnneeUniversitaire(anneeUniversitaire);

        reservation.setEstValide(true);

        reservation.setEtudiants(new ArrayList<>());
        reservation.getEtudiants().add(etudiant);

        reservationRepository.save(reservation);

        chambreDisponible.getReservations().add(reservation);

        chambreRepository.save(chambreDisponible);

        return reservation;
    }

    private Date calculerAnneUniversitaire(LocalDate date) {

        int debut = date.getMonthValue() >= 9
                ? date.getYear()
                : date.getYear() - 1;

        return java.sql.Date.valueOf(
                LocalDate.of(debut, 9, 1));
    }

    private long nbReservations(
            Chambre c, Date anneeUniversitaire) {

        return c.getReservations().stream()
                .filter(r -> anneeUniversitaire.equals(
                        r.getAnneeUniversitaire()))
                .count();
    }

    private long capacite(TypeChambre type) {
        return switch (type) {
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
        };
    }



    @Override
    @Transactional
    public Reservation annulerReservation(Long cinEtudiant) {

        Reservation reservation = reservationRepository
                .findByEtudiantsCin(cinEtudiant)
                .stream()
                .filter(Reservation::isEstValide)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucune reservation valide pour cet etudiant"));

        reservation.getEtudiants().removeIf(
                e -> cinEtudiant.equals(e.getCin()));

        if (reservation.getEtudiants().isEmpty()) {

            reservation.setEstValide(false);

            for (Chambre chambre : chambreRepository.findAll()) {

                if (chambre.getReservations().remove(reservation)) {
                    chambreRepository.save(chambre);
                }
            }
        }

        return reservationRepository.save(reservation);
    }


    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            Date anneeUniversite, String nomUniversite) {

        return reservationRepository
                .getReservationParAnneeUniversitaireEtNomUniversite(
                        anneeUniversite, nomUniversite);
    }


}

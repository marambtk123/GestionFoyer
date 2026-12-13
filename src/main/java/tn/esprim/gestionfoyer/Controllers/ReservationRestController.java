package tn.esprim.gestionfoyer.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.Services.IReservationService;
import tn.esprim.gestionfoyer.entities.Reservation;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationRestController {

    @Autowired
    private IReservationService reservationService;

    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.retrieveAllReservations();
    }

    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(
            @PathVariable("reservation-id") String reservationId) {
        return reservationService.retrieveReservation(reservationId);
    }

    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation r) {
        return reservationService.addReservation(r);
    }

    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(
            @PathVariable("reservation-id") String reservationId) {
        reservationService.removeReservation(reservationId);
    }

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation r) {
        return reservationService.modifyReservation(r);
    }



    // Service 1 : http://localhost:8088/foyer/reservation/ajouter-reservation/1/numCIN
    @Operation(description = "ajouter une réservation pour un étudiant dans un bloc")
    @PostMapping("/ajouter-reservation/{idBloc}/{cin}")
    public Reservation ajouterReservation(@PathVariable("idBloc") Long idBloc, @PathVariable("cin") Long cin) {
        return reservationService.ajouterReservation(idBloc, cin);
    }


// Service 2 : Annuler une reservation

    @Operation(description = "Annuler une reservation selon le CIN de l'etudiant")
    @PutMapping("/annuler-reservation/{cin}")
    public Reservation annulerReservation(
            @PathVariable("cin") Long cin) {

        return reservationService.annulerReservation(cin);

    }

// Service 3 : Recherche des reservations

    @Operation(description = "Afficher les reservations par annee universitaire et nom universite")
    @GetMapping("/reservations-par-annee-et-universite")
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @RequestParam("anneeUniversite")
            @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversite,
            @RequestParam("nomUniversite") String nomUniversite) {

        return reservationService
                .getReservationParAnneeUniversitaireEtNomUniversite(
                        anneeUniversite, nomUniversite);
    }



}
package tn.esprim.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprim.gestionfoyer.entities.Reservation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Date;

import java.util.List;

@Repository

public interface ReservationRepository extends JpaRepository<Reservation,String> {
    List<Reservation> findByEstValideTrue();
    List<Reservation> findByEtudiantsCin(long cin);

    @Query("SELECT DISTINCT r FROM Chambre c " +
            "JOIN c.reservations r " +
            "WHERE r.anneeUniversitaire = :annee " +
            "AND c.bloc.foyer.universite.nomUniversite = :nom")
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @Param("annee") Date anneeUniversite,
            @Param("nom") String nomUniversite);




}


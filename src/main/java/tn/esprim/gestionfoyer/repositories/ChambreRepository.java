package tn.esprim.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.TypeChambre;
import java.util.Date;

import java.util.List;

@Repository

public interface ChambreRepository extends JpaRepository<Chambre,Long> {

    @Query("SELECT c FROM Chambre c WHERE c.bloc.foyer.universite.nomUniversite = :nom")
    List<Chambre> trouverChambreParNomUniversite(
            @Param("nom") String nomUniversite);



    List<Chambre> findByTypeC(TypeChambre typeC);
    List<Chambre> findByBlocNomBloc(String nomBloc);
    Chambre findByNumeroChambre(long numeroChambre);

    List<Chambre> findAllByNumeroChambreIn(List<Long> numChambres);


    @Query("SELECT c FROM Chambre c " +
            "WHERE c.bloc.foyer.universite.nomUniversite = :nom " +
            "AND c.typeC = :type " +
            "AND NOT EXISTS (" +
            "SELECT r FROM Chambre ch JOIN ch.reservations r " +
            "WHERE ch.idChambre = c.idChambre " +
            "AND r.anneeUniversitaire = :annee " +
            "AND r.estValide = true)")
    List<Chambre> getChambresNonReservees(
            @Param("nom") String nomUniversite,
            @Param("type") TypeChambre type,
            @Param("annee") Date anneeUniversitaire);



}

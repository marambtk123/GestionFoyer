package tn.esprim.gestionfoyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


import java.io.Serializable;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Chambre implements Serializable {
   @Id
   @GeneratedValue (strategy = GenerationType.IDENTITY)
   private Long idChambre;


    private Long numeroChambre ;
    @Enumerated (EnumType.STRING)

    private TypeChambre typeC;
    @JsonIgnore
    @ManyToOne
    private Bloc bloc;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Reservation> reservations;
}

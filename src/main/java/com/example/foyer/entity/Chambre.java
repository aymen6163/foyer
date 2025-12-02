package com.example.foyer.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Set;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Chambre implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
   private long idChambre;

   private long numeroChambre;

    @Enumerated(EnumType.STRING)
   private TypeChambre typeChambre;

    @JsonIgnore
    @ToString.Exclude
    @ManyToOne
   private Bloc bloc;

    @JsonIgnore
    @ToString.Exclude
    @OneToMany
   private Set<Reservation> reservations;
}

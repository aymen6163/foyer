package com.example.foyer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Reservation implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
   private String idReservation;

    private Date anneeUniversitaire;

   private boolean estValide;

    @ToString.Exclude
    @ManyToMany
   private Set<Etudiant> etudiants;
}

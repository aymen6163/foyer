package com.example.foyer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Universite implements Serializable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Setter(AccessLevel.NONE)
       private long idUniversite;

        private String nomUniversite;

       private String adresse;

        @ToString.Exclude
        @OneToOne
       private Foyer foyer;
}

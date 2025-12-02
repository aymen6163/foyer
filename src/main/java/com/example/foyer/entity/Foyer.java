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
public class Foyer implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
   private  long idFoyer;

  private  String nomFoyer;

   private long capaciteFoyer;

    @ToString.Exclude
    @OneToOne(mappedBy = "foyer")
    @JsonIgnore
   private Universite universite;

    @JsonIgnore
    @ToString.Exclude
    @OneToMany(mappedBy = "foyer",cascade = CascadeType.ALL)
    private Set<Bloc> blocs;
}

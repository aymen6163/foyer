package com.example.foyer.entity;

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
public class Bloc implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private long idBloc;

    private String nomBloc;

    private    long capaciteBloc;

    @ToString.Exclude
    @ManyToOne
     private    Foyer foyer;

    @ToString.Exclude
    @OneToMany(mappedBy = "bloc")
     private Set<Chambre> chambres;
}

package com.example.foyer.service;

import com.example.foyer.entity.Foyer;

import java.util.List;

public interface FoyerInterface {
    Foyer addFoyer(Foyer foyer);
    List<Foyer> getAllFoyers();
    Foyer getFoyerById(long idFoyer);
    void deleteFoyer(long idFoyer);
    Foyer updateFoyer(Foyer foyer);
    Foyer ajouterFoyerEtAffecterAUniversite (Foyer foyer, long idUniversite) ;

}

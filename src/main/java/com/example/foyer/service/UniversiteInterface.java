package com.example.foyer.service;

import com.example.foyer.entity.Universite;

import java.util.List;

public interface UniversiteInterface {
    Universite addUniversite(Universite universite);
    List<Universite> getAllUniversites();
    Universite getUniversiteById(long idUniversite);
    void deleteUniversite(long idUniversite);
    Universite updateUniversite(Universite universite);
    Universite affecterFoyerAUniversite (long idFoyer, String nomUniversite) ;
    Universite desaffecterFoyerAUniversite (long idUniversite) ;
}

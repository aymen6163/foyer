package com.example.foyer.service;

import com.example.foyer.entity.Etudiant;

import java.util.List;

public interface EtudiantInterface {
    Etudiant addEtudiant(Etudiant etudiant);
    List<Etudiant> getAllEtudiants();
    Etudiant getEtudiantById(long idEtudiant);
    void deleteEtudiant(long idEtudiant);
    Etudiant updateEtudiant(Etudiant etudiant);
}

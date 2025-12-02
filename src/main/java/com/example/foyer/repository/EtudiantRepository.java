package com.example.foyer.repository;

import com.example.foyer.entity.Etudiant;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantRepository extends CrudRepository<Etudiant,Long> {

    Etudiant findByCinEtudiant(long cinEtudiant);
}

package com.example.foyer.service;

import com.example.foyer.entity.Foyer;
import com.example.foyer.entity.Universite;
import com.example.foyer.repository.FoyerRepository;
import com.example.foyer.repository.UniversiteRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
@Slf4j
public class FoyerService implements FoyerInterface{
    FoyerRepository foyerRepository;
    UniversiteRepository universiteRepository;

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);


    }
    @Override
    public List<Foyer> getAllFoyers() {
        return (List<Foyer>) foyerRepository.findAll();
    }
    @Override
    public Foyer getFoyerById(long idFoyer) {
        return foyerRepository.findById(idFoyer).get();
    }
    @Override
    public void deleteFoyer(long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }
    @Override
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {
        Foyer foyer1 = foyerRepository.save(foyer);
        Universite universite = universiteRepository.findById(idUniversite).get();
        universite.setFoyer(foyer1);
        universiteRepository.save(universite);
        return foyer1 ;
    }
}

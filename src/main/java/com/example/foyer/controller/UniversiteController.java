package com.example.foyer.controller;

import com.example.foyer.entity.Universite;
import com.example.foyer.service.UniversiteInterface;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequestMapping("api/univeristes")
public class UniversiteController {
    UniversiteInterface universiteService;

    @PostMapping("add")
    public Universite addingUniversite(@RequestBody Universite universite){
        return universiteService.addUniversite(universite);
    }
    @GetMapping("getAll")
    public List<Universite> gettingAllUniversite(){
        return universiteService.getAllUniversites();
    }

    @GetMapping("get")
    public Universite gettingUniversite(@RequestParam("idUniversite") long idUniversite){
        return universiteService.getUniversiteById(idUniversite);
    }

    @DeleteMapping("delete/{idUniversite}")
    public void deletingUniversite(@PathVariable("idUniversite") long idUniversite){
        universiteService.deleteUniversite(idUniversite);
    }

    @PutMapping("update")
    public Universite updatingUniversite(@RequestBody Universite universite){
        return universiteService.updateUniversite(universite);
    }

    @PutMapping("affecter-foyer-universite")
    public Universite affecterFoyerAUniversite (@RequestParam("idFoyer") long idFoyer, @RequestParam("nomUniversite") String nomUniversite){
        return universiteService.affecterFoyerAUniversite(idFoyer,nomUniversite);
    }
    @PutMapping("desaffecter-foyer-universite")
    public Universite desaffecterFoyerAUniversite (@RequestParam("idUniversite") long idUniversite){
        return universiteService.desaffecterFoyerAUniversite(idUniversite);

    }
}
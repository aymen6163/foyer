package com.example.foyer.service;

import com.example.foyer.entity.Chambre;
import com.example.foyer.entity.TypeChambre;

import java.util.List;

public interface ChambreInterface {
    Chambre addChambre(Chambre chambre);
    List<Chambre> getAllChambres();
    Chambre getChambreById(long idChambre);
    void deleteChambre(long idChambre);
    Chambre updateChambre(Chambre chambre);
    List<Chambre>  getChambresParNomUniversite( String nomUniversite) ;
    List<Chambre> getChambresParBlocEtTypeKeyWord(long idBloc, TypeChambre typeC) ;
    List<Chambre> getChambresParBlocEtTypeJPQL(long idBloc, TypeChambre typeC) ;
    List<Chambre>  getChambresNonReserveParNomUniversiteEtTypeChambre( String nomUniversite,TypeChambre type) ;
}


package com.example.foyer.service;

import com.example.foyer.entity.Bloc;

import java.util.List;

public interface BlocInterface {
    Bloc addBloc(Bloc bloc);
    List<Bloc> getAllBlocs();
    Bloc getBlocById(long idBloc);
    void deleteBloc(long idBloc);
    Bloc updateBloc(Bloc bloc);

    Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) ;



}

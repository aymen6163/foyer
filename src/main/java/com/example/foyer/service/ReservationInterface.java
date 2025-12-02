package com.example.foyer.service;

import com.example.foyer.entity.Reservation;

import java.util.Date;
import java.util.List;

public interface ReservationInterface {
    List<Reservation> getAllReservations();
    Reservation getReservationById(String idReservation);
    void deleteReservation(String idReservation);
    Reservation updateReservation(Reservation reservation);
    Reservation ajouterReservation (long idChambre, long cinEtudiant) ;
    Reservation annulerReservation (long cinEtudiant) ;

    List<Reservation>  getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
}



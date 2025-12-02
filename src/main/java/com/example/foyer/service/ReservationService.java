package com.example.foyer.service;

import com.example.foyer.entity.*;
import com.example.foyer.repository.BlocRepository;
import com.example.foyer.repository.ChambreRepository;
import com.example.foyer.repository.EtudiantRepository;
import com.example.foyer.repository.ReservationRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.*;
@Service
@AllArgsConstructor
@Slf4j
public class ReservationService implements ReservationInterface {
    ReservationRepository reservationRepository;
    EtudiantRepository etudiantRepository;
    ChambreRepository chambreRepository;
    BlocRepository blocRepository;

    @Override
    public List<Reservation> getAllReservations() {
        return (List<Reservation>) reservationRepository.findAll();
    }

    @Override
    public Reservation getReservationById(String idReservation) {
        return reservationRepository.findById(idReservation).get();
    }

    @Override
    public void deleteReservation(String idReservation) {
        reservationRepository.deleteById(idReservation);

    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation ajouterReservation(long idBloc, long cinEtudiant) {

        if (reservationRepository.findForReservation(idBloc) != null) {
            Reservation reservation = reservationRepository.findForReservation(idBloc);
            reservation.getEtudiants().add(etudiantRepository.findByCinEtudiant(cinEtudiant));
            Chambre chambre = chambreRepository.findByReservationsIdReservation(reservation.getIdReservation());
            switch (chambre.getTypeChambre()) {
                case TRIPLE:
                    if (reservation.getEtudiants().size() == 3){
                        reservation.setEstValide(false);
                    }
                    break;
                case DOUBLE:
                    reservation.setEstValide(false);
                    break;
            }
            return reservationRepository.save(reservation);
        } else {
            List<Etudiant> etudiants = new ArrayList<Etudiant>();
            etudiants.add(etudiantRepository.findByCinEtudiant(cinEtudiant));
            Reservation reservation = Reservation.builder().anneeUniversitaire(new Date()).etudiants((Set<Etudiant>) etudiants).build();
            Chambre chambre = chambreRepository.getForReservation(idBloc);
            Bloc bloc =blocRepository.findById(idBloc).get();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            String idReservation = chambre.getIdChambre()+bloc.getNomBloc()+calendar.get(Calendar.YEAR);
            reservation.setIdReservation(idReservation);
            if (chambre.getTypeChambre().equals(TypeChambre.SIMPLE)){
                reservation.setEstValide(false);
            }else {
                reservation.setEstValide(true);
            }

            return reservationRepository.save(reservation);
        }


    }

    @Override
    public Reservation annulerReservation(long cinEtudiant) {
        Reservation reservation = reservationRepository.findByEtudiantsCinEtudiantAndAnneeUniversitaire(cinEtudiant, Year.now().getValue());
        Etudiant etudiant = etudiantRepository.findByCinEtudiant(cinEtudiant);
        reservation.getEtudiants().remove(etudiant);
        reservation.setEstValide(true);
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(anneeUniversite);
        return reservationRepository.findByAnneeUniversitaire_YearAndNomUnuiversite(calendar.get(Calendar.YEAR), nomUniversite);

    }
}

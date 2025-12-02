package com.example.foyer.repository;

import com.example.foyer.entity.Bloc;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlocRepository extends CrudRepository<Bloc,Long> {
    List<Bloc> findByFoyerUniversiteIdUniversite(long idUniversite);
}
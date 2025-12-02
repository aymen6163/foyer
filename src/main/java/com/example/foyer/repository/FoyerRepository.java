package com.example.foyer.repository;

import com.example.foyer.entity.Foyer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoyerRepository extends CrudRepository<Foyer,Long> {
}

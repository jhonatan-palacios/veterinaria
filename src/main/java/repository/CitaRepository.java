package com.veterinaria.demoveterinaria_api.repository;

import com.veterinaria.demoveterinaria_api.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {

}
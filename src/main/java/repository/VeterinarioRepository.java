package repository;

package com.veterinaria.demoveterinaria_api.repository;

import com.veterinaria.demoveterinaria_api.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Integer> {

}

package repository;

import com.veterinaria.demoveterinaria_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Hereda de JpaRepository, pasándole la Entidad (Cliente) y el tipo de su PK (Integer)
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    // Los métodos CRUD básicos se heredan automáticamente.
}
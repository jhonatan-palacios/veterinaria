package service;

import com.veterinaria.demoveterinaria_api.model.Cita;
import com.veterinaria.demoveterinaria_api.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    // Guardar o Actualizar una Cita
    public Cita save(Cita cita) {
        // Regla de negocio básica: Validación del estado de cita (Requisito 4)
        if (cita.getEstado() == null || cita.getEstado().isEmpty()) {
            // Establece un estado por defecto si no se especifica
            cita.setEstado("Programada");
        }
        // Se podría validar que el estado sea uno de los permitidos ("Programada", "Atendida", "Cancelada")
        return citaRepository.save(cita);
    }

    // Obtener todas las Citas
    public List<Cita> findAll() {
        return citaRepository.findAll();
    }

    // Obtener una Cita por ID
    public Optional<Cita> findById(Integer id) {
        return citaRepository.findById(id);
    }

    // Eliminar una Cita por ID
    public void deleteById(Integer id) {
        citaRepository.deleteById(id);
    }
}
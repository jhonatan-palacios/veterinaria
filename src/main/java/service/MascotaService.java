package service;

import com.veterinaria.demoveterinaria_api.model.Mascota;
import com.veterinaria.demoveterinaria_api.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    // Guardar o Actualizar una Mascota
    public Mascota save(Mascota mascota) {
        // En un servicio real, se verificaría la existencia del Cliente (Foreign Key)
        return mascotaRepository.save(mascota);
    }

    // Obtener todas las Mascotas
    public List<Mascota> findAll() {
        return mascotaRepository.findAll();
    }

    // Obtener una Mascota por ID
    public Optional<Mascota> findById(Integer id) {
        return mascotaRepository.findById(id);
    }

    // Eliminar una Mascota por ID
    public void deleteById(Integer id) {
        mascotaRepository.deleteById(id);
    }
}
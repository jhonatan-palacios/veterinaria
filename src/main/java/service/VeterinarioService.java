package service;

import com.veterinaria.demoveterinaria_api.model.Veterinario;
import com.veterinaria.demoveterinaria_api.repository.VeterinarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    // Guardar o Actualizar un Veterinario
    public Veterinario save(Veterinario veterinario) {
        return veterinarioRepository.save(veterinario);
    }

    // Obtener todos los Veterinarios
    public List<Veterinario> findAll() {
        return veterinarioRepository.findAll();
    }

    // Obtener un Veterinario por ID
    public Optional<Veterinario> findById(Integer id) {
        return veterinarioRepository.findById(id);
    }

    // Eliminar un Veterinario por ID
    public void deleteById(Integer id) {
        veterinarioRepository.deleteById(id);
    }
}
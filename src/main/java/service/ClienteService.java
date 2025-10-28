package service;


import com.veterinaria.demoveterinaria_api.model.Cliente;
import com.veterinaria.demoveterinaria_api.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Indica a Spring que esta clase es un componente de servicio
public class ClienteService {

    @Autowired // Inyecta la dependencia del repositorio
    private ClienteRepository clienteRepository;

    // Guardar o Actualizar un Cliente
    public Cliente save(Cliente cliente) {
        // Regla de negocio básica: Se podría añadir una validación para documento único aquí
        return clienteRepository.save(cliente);
    }

    // Obtener todos los Clientes
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    // Obtener un Cliente por ID
    public Optional<Cliente> findById(Integer id) {
        return clienteRepository.findById(id);
    }

    // Eliminar un Cliente por ID
    public void deleteById(Integer id) {
        clienteRepository.deleteById(id);
    }
}
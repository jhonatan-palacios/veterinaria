package controller;

import com.veterinaria.demoveterinaria_api.model.Cliente;
import com.veterinaria.demoveterinaria_api.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Indica que es un controlador REST
@RequestMapping("/api/clientes") // Mapeo base para todos los endpoints de Cliente
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // POST: Crear un nuevo cliente (C - Create)
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente cliente) {
        Cliente nuevoCliente = clienteService.save(cliente);
        return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED); // Código 201
    }

    // GET: Obtener todos los clientes (R - Read)
    @GetMapping
    public ResponseEntity<List<Cliente>> obtenerClientes() {
        List<Cliente> clientes = clienteService.findAll();
        return ResponseEntity.ok(clientes); // Código 200
    }

    // GET: Obtener un cliente por ID (R - Read)
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerClientePorId(@PathVariable Integer id) {
        return clienteService.findById(id)
                .map(ResponseEntity::ok) // Si existe, retorna 200 OK
                .orElse(ResponseEntity.notFound().build()); // Si no existe, retorna 404 NOT FOUND
    }

    // PUT: Actualizar un cliente existente (U - Update)
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable Integer id, @RequestBody Cliente clienteDetails) {
        return clienteService.findById(id)
                .map(clienteExistente -> {
                    // Actualiza los campos con la nueva información
                    clienteExistente.setNombre(clienteDetails.getNombre());
                    clienteExistente.setDocumento(clienteDetails.getDocumento());
                    clienteExistente.setTelefono(clienteDetails.getTelefono());
                    clienteExistente.setCorreo(clienteDetails.getCorreo());
                    clienteExistente.setDireccion(clienteDetails.getDireccion());

                    Cliente clienteActualizado = clienteService.save(clienteExistente);
                    return ResponseEntity.ok(clienteActualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar un cliente por ID (D - Delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {
        return clienteService.findById(id)
                .map(cliente -> {
                    clienteService.deleteById(id);
                    return ResponseEntity.noContent().<Void>build(); // Código 204 (Éxito sin contenido)
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
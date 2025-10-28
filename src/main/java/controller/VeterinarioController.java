package controller;

import com.veterinaria.demoveterinaria_api.model.Veterinario;
import com.veterinaria.demoveterinaria_api.service.VeterinarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
public class VeterinarioController {

    @Autowired
    private VeterinarioService veterinarioService;

    // POST: Crear nuevo
    @PostMapping
    public ResponseEntity<Veterinario> crearVeterinario(@RequestBody Veterinario veterinario) {
        Veterinario nuevoVeterinario = veterinarioService.save(veterinario);
        return new ResponseEntity<>(nuevoVeterinario, HttpStatus.CREATED);
    }

    // GET: Obtener todos
    @GetMapping
    public ResponseEntity<List<Veterinario>> obtenerVeterinarios() {
        List<Veterinario> veterinarios = veterinarioService.findAll();
        return ResponseEntity.ok(veterinarios);
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Veterinario> obtenerVeterinarioPorId(@PathVariable Integer id) {
        return veterinarioService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT: Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Veterinario> actualizarVeterinario(@PathVariable Integer id, @RequestBody Veterinario details) {
        return veterinarioService.findById(id)
                .map(existente -> {
                    existente.setNombre(details.getNombre());
                    existente.setEspecialidad(details.getEspecialidad());
                    existente.setRegistroProfesional(details.getRegistroProfesional());
                    Veterinario actualizado = veterinarioService.save(existente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVeterinario(@PathVariable Integer id) {
        return veterinarioService.findById(id)
                .map(v -> {
                    veterinarioService.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
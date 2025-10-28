package controller;

import com.veterinaria.demoveterinaria_api.model.Cita;
import com.veterinaria.demoveterinaria_api.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    // POST: Crear nueva
    @PostMapping
    public ResponseEntity<Cita> crearCita(@RequestBody Cita cita) {
        Cita nuevaCita = citaService.save(cita);
        return new ResponseEntity<>(nuevaCita, HttpStatus.CREATED);
    }

    // GET: Obtener todas
    @GetMapping
    public ResponseEntity<List<Cita>> obtenerCitas() {
        List<Cita> citas = citaService.findAll();
        return ResponseEntity.ok(citas);
    }

    // GET: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cita> obtenerCitaPorId(@PathVariable Integer id) {
        return citaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT: Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Cita> actualizarCita(@PathVariable Integer id, @RequestBody Cita details) {
        return citaService.findById(id)
                .map(existente -> {
                    existente.setFechaHora(details.getFechaHora());
                    existente.setMotivo(details.getMotivo());
                    existente.setEstado(details.getEstado());
                    // Las FK (mascota y veterinario) se asumen inmutables en este PUT
                    Cita actualizada = citaService.save(existente);
                    return ResponseEntity.ok(actualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCita(@PathVariable Integer id) {
        return citaService.findById(id)
                .map(c -> {
                    citaService.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
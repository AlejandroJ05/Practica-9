package com.uma.example.springuma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.uma.example.springuma.model.Medico;
import com.uma.example.springuma.model.MedicoService;

// Importaciones de Micrometer añadidas
import io.micrometer.core.annotation.Timed;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

@RestController
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    private final Counter medicosRegistradosCounter;

    public MedicoController(MeterRegistry registry) {
        this.medicosRegistradosCounter = Counter.builder("hospital.medicos.registrados.total")
                .description("Número total de médicos registrados en el sistema")
                .register(registry);
    }

    @GetMapping("/medico/{id}")
    @Timed(value = "hospital.medicos.consulta.tiempo", description = "Tiempo de respuesta al consultar médico por ID", histogram = true)
    public Medico getMedico(@PathVariable("id") Long id) {
        return medicoService.getMedico(id);
    }

    @PostMapping(value = "/medico", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> saveMedico(@RequestBody Medico medico) {
        try {
            medicoService.addMedico(medico);

            medicosRegistradosCounter.increment();

            return ResponseEntity.status(201).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("El medico ya existe");
        }
    }

    @PutMapping(value = "/medico", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> updateMedico(@RequestBody Medico medico) {
        try {
            medicoService.updateMedico(medico);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error al actualizar el medico");
        }
    }

    @DeleteMapping("/medico/{id}")
    public ResponseEntity<?> deleteMedico(@PathVariable("id") Long id) {
        try {
            Medico medico = medicoService.getMedico(id);
            System.out.println(medico);
            if (medico != null) {
                medicoService.removeMedicoID(id);
                return ResponseEntity.ok().build();
            } else {
                return ResponseEntity.internalServerError().build();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error al eliminar el medico");
        }
    }

    @GetMapping("/medico/dni/{dni}")
    @Timed(value = "hospital.medicos.consulta.dni.tiempo", description = "Tiempo de respuesta al consultar médico por DNI", histogram = true)
    public ResponseEntity<Medico> getMedicoByDni(@PathVariable("dni") String dni) {
        Medico medico = medicoService.getMedicoByDni(dni);
        if (medico != null) {
            return ResponseEntity.ok(medico);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
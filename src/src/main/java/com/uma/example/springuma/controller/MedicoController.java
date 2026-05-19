package com.uma.example.springuma.controller;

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

import io.micrometer.core.annotation.Timed;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

import java.util.Optional;

/**
 * REST controller for managing medical doctors.
 */
@RestController
public class MedicoController {

    private final MedicoService medicoService;
    private final Counter medicosRegistradosCounter;

    /**
     * Constructs a new MedicoController.
     *
     * @param medicoService the service for doctor operations
     * @param registry the meter registry for metrics
     */
    public MedicoController(MedicoService medicoService, MeterRegistry registry) {
        this.medicoService = medicoService;
        this.medicosRegistradosCounter = Counter.builder("hospital.medicos.registrados.total")
                .description("Número total de médicos registrados en el sistema")
                .register(registry);
    }

    /**
     * Retrieves a doctor by their ID.
     *
     * @param id the doctor's ID
     * @return the doctor if found, or 404 otherwise
     */
    @GetMapping("/medico/{id}")
    @Timed(value = "hospital.medicos.consulta.tiempo", description = "Tiempo de respuesta al consultar médico por ID", histogram = true)
    public ResponseEntity<Medico> getMedico(@PathVariable("id") Long id) {
        return medicoService.getMedico(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Saves a new doctor.
     *
     * @param medico the doctor to save
     * @return 201 created if successful, 500 otherwise
     */
    @PostMapping(value = "/medico", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> saveMedico(@RequestBody Medico medico) {
        try {
            medicoService.addMedico(medico);
            medicosRegistradosCounter.increment();
            return ResponseEntity.status(201).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("El medico ya existe o hubo un error al guardarlo");
        }
    }

    /**
     * Updates an existing doctor.
     *
     * @param medico the doctor with updated data
     * @return 204 no content if successful, 500 otherwise
     */
    @PutMapping(value = "/medico", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> updateMedico(@RequestBody Medico medico) {
        try {
            medicoService.updateMedico(medico);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al actualizar el medico");
        }
    }

    /**
     * Deletes a doctor by their ID.
     *
     * @param id the doctor's ID
     * @return 200 OK if successful, 500 or 404 otherwise
     */
    @DeleteMapping("/medico/{id}")
    public ResponseEntity<?> deleteMedico(@PathVariable("id") Long id) {
        return medicoService.getMedico(id)
                .map(m -> {
                    medicoService.removeMedicoID(id);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Retrieves a doctor by their DNI.
     *
     * @param dni the doctor's DNI
     * @return the doctor if found, or 404 otherwise
     */
    @GetMapping("/medico/dni/{dni}")
    @Timed(value = "hospital.medicos.consulta.dni.tiempo", description = "Tiempo de respuesta al consultar médico por DNI", histogram = true)
    public ResponseEntity<Medico> getMedicoByDni(@PathVariable("dni") String dni) {
        return medicoService.getMedicoByDni(dni)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
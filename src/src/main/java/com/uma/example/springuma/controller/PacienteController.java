package com.uma.example.springuma.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.uma.example.springuma.model.Paciente;
import com.uma.example.springuma.model.PacienteService;

/**
 * REST controller for managing patients.
 */
@RestController
public class PacienteController {

    private final PacienteService pacienteService;

    /**
     * Constructs a new PacienteController.
     *
     * @param pacienteService the service for patient operations
     */
    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    /**
     * Retrieves a patient by their ID.
     *
     * @param id the patient's ID
     * @return the patient if found, or 404 otherwise
     */
    @GetMapping("/paciente/{id}")
    public ResponseEntity<Paciente> getPaciente(@PathVariable("id") Long id) {
        return pacienteService.getPaciente(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Lists all patients assigned to a doctor.
     *
     * @param id the doctor's ID
     * @return list of patients
     */
    @GetMapping("/paciente/medico/{id}")
    public List<Paciente> getPacientes(@PathVariable("id") Long id) {
        return pacienteService.getPacientesMedico(id);
    }

    /**
     * Saves a new patient.
     *
     * @param paciente the patient to save
     * @return 201 created if successful, 500 otherwise
     */
    @PostMapping(value = "/paciente", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> savePaciente(@RequestBody Paciente paciente) {
        try {
            pacienteService.addPaciente(paciente);
            return ResponseEntity.status(201).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("El paciente ya existe o hubo un error al guardarlo");
        }
    }

    /**
     * Updates an existing patient.
     *
     * @param paciente the patient with updated data
     * @return 204 no content if successful, 500 otherwise
     */
    @PutMapping(value = "/paciente", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> updateCuenta(@RequestBody Paciente paciente) {
        try {
            pacienteService.updatePaciente(paciente);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al actualizar el paciente");
        }
    }

    /**
     * Deletes a patient by their ID.
     *
     * @param id the patient's ID
     * @return 200 OK if successful, 404 or 500 otherwise
     */
    @DeleteMapping("/paciente/{id}")
    public ResponseEntity<?> deleteCuenta(@PathVariable("id") Long id) {
        return pacienteService.getPaciente(id)
                .map(p -> {
                    pacienteService.removePaciente(p);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

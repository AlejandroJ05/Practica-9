package com.uma.example.springuma.model;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

/**
 * Service class for managing patients (Paciente).
 */
@Service
public class PacienteService {

    private final RepositoryPaciente repositoryPaciente;

    public PacienteService(RepositoryPaciente repositoryPaciente) {
        this.repositoryPaciente = repositoryPaciente;
    }

    /**
     * Retrieves all patients.
     *
     * @return list of all patients
     */
    public List<Paciente> getAllPacientes() {
        return repositoryPaciente.findAll();
    }

    /**
     * Retrieves a patient by their ID.
     *
     * @param id the patient's ID
     * @return an Optional containing the patient if found
     */
    public Optional<Paciente> getPaciente(Long id) {
        return repositoryPaciente.findById(id);
    }

    /**
     * Adds a new patient.
     *
     * @param p the patient to add
     * @return the saved patient
     */
    public Paciente addPaciente(Paciente p) {
        return repositoryPaciente.saveAndFlush(p);
    }

    /**
     * Updates an existing patient.
     *
     * @param p the patient with updated data
     */
    public void updatePaciente(Paciente p) {
        repositoryPaciente.save(p);
    }

    /**
     * Removes a patient.
     *
     * @param p the patient to remove
     */
    public void removePaciente(Paciente p) {
        repositoryPaciente.delete(p);
    }

    /**
     * Removes a patient by their ID.
     *
     * @param id the patient's ID
     */
    public void removePacienteID(Long id) {
        repositoryPaciente.deleteById(id);
    }

    /**
     * Retrieves all patients assigned to a specific doctor.
     *
     * @param id the doctor's ID
     * @return list of patients for the doctor
     */
    public List<Paciente> getPacientesMedico(Long id) {
        return repositoryPaciente.findByMedicoId(id);
    }
}

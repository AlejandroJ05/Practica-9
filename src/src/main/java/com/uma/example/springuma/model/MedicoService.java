package com.uma.example.springuma.model;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

/**
 * Service class for managing medical doctors (Medico).
 */
@Service
public class MedicoService {

    private final RepositoryMedico repositoryMedico;

    public MedicoService(RepositoryMedico repositoryMedico) {
        this.repositoryMedico = repositoryMedico;
    }

    /**
     * Retrieves all doctors in the system.
     *
     * @return a list of all doctors
     */
    public List<Medico> getAllMedicos() {
        return repositoryMedico.findAll();
    }

    /**
     * Retrieves a doctor by their unique identifier.
     *
     * @param id the unique identifier of the doctor
     * @return an Optional containing the doctor if found, empty otherwise
     */
    public Optional<Medico> getMedico(Long id) {
        return repositoryMedico.findById(id);
    }

    /**
     * Adds a new doctor to the system.
     *
     * @param m the doctor to add
     * @return the saved doctor
     */
    public Medico addMedico(Medico m) {
        return repositoryMedico.saveAndFlush(m);
    }

    /**
     * Updates an existing doctor's information.
     *
     * @param m the doctor with updated information
     */
    public void updateMedico(Medico m) {
        repositoryMedico.save(m);
    }

    /**
     * Removes a doctor from the system.
     *
     * @param m the doctor to remove
     */
    public void removeMedico(Medico m) {
        repositoryMedico.delete(m);
    }

    /**
     * Removes a doctor from the system by their ID.
     *
     * @param id the unique identifier of the doctor to remove
     */
    public void removeMedicoID(Long id) {
        repositoryMedico.deleteById(id);
    }

    /**
     * Retrieves a doctor by their DNI.
     *
     * @param dni the DNI of the doctor
     * @return an Optional containing the doctor if found, empty otherwise
     */
    public Optional<Medico> getMedicoByDni(String dni) {
        return repositoryMedico.getMedicoByDni(dni);
    }
}

package com.uma.example.springuma.model;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryMedico extends JpaRepository<Medico, Long> {

    Optional<Medico> getMedicoByDni(String dni);

}

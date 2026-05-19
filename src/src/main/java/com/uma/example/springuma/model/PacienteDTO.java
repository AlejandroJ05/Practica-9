package com.uma.example.springuma.model;

/**
 * Data Transfer Object for Paciente.
 */
public record PacienteDTO(Long id, String nombre, int edad, String cita, String dni, Long medicoId) {
}

package com.ejemplo.helpdesk;

/**
 * Datos de un técnico de soporte.
 *
 * @param id identificador generado
 * @param nombre nombre
 * @param email correo electrónico
 * @param especialidad especialidad
 * @author Darius Joanito Marinescu
 */
public record TecnicoDTO(
        Long id,
        String nombre,
        String email,
        String especialidad) {
}

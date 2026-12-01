package com.ejemplo.helpdesk;

/**
 * Datos de una categoría de incidencias.
 *
 * @param id identificador generado
 * @param nombre nombre
 * @param descripcion descripción
 * @author Darius Joanito Marinescu
 */
public record CategoriaDTO(
        Long id,
        String nombre,
        String descripcion) {
}

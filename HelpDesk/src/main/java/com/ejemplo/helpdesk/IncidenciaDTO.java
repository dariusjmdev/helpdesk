package com.ejemplo.helpdesk;

/**
 * Representación pública de una incidencia.
 *
 * @param id identificador generado
 * @param titulo título
 * @param descripcion descripción
 * @param prioridad prioridad
 * @param estado estado
 * @param tecnico nombre del técnico
 * @param categoria nombre de la categoría
 * @author Darius Joanito Marinescu
 */
public record IncidenciaDTO(
        Long id,
        String titulo,
        String descripcion,
        String prioridad,
        String estado,
        String tecnico,
        String categoria) {
}

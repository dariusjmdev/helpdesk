package com.ejemplo.helpdesk;

/**
 * Datos de entrada para crear o actualizar una incidencia.
 *
 * @param titulo título
 * @param descripcion descripción
 * @param prioridad prioridad
 * @param estado estado
 * @param tecnicoId identificador del técnico
 * @param categoriaId identificador de la categoría
 * @param tecnico nombre del técnico usado en las peticiones de las primeras sesiones
 * @author Darius Joanito Marinescu
 */
public record IncidenciaPeticionDTO(
        String titulo,
        String descripcion,
        String prioridad,
        String estado,
        Long tecnicoId,
        Long categoriaId,
        String tecnico) {
}

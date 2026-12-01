package com.ejemplo.helpdesk;

/**
 * Incidencia del CRUD en memoria trabajado antes de incorporar JPA.
 *
 * @param id identificador asignado por el servidor
 * @param titulo título de la incidencia
 * @param descripcion descripción de la incidencia
 * @param prioridad prioridad de la incidencia
 * @param estado estado de la incidencia
 * @param tecnico nombre del técnico
 * @author Darius Joanito Marinescu
 */
public record IncidenciaEnMemoria(Integer id, String titulo, String descripcion,
                                 String prioridad, String estado, String tecnico) {
}

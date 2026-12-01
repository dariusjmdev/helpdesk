package com.ejemplo.helpdesk;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Expone las operaciones HTTP del ejercicio en memoria.
 *
 * @author Darius Joanito Marinescu
 */
@RestController
@RequestMapping({"/sesion7/incidencias", "/sesion8/incidencias"})
public class IncidenciaEnMemoriaController {
    private final IncidenciaEnMemoriaService servicio;

    /**
     * Inyecta el servicio del ejercicio en memoria.
     * @param servicio servicio de incidencias en memoria
     */
    public IncidenciaEnMemoriaController(IncidenciaEnMemoriaService servicio) {
        this.servicio = servicio;
    }

    /**
     * Lista las incidencias en memoria.
     * @param estado estado opcional
     * @param prioridad prioridad opcional
     * @return incidencias coincidentes
     */
    @GetMapping
    public List<IncidenciaEnMemoria> listar(@RequestParam(required = false) String estado,
                                           @RequestParam(required = false) String prioridad) {
        return servicio.listar(estado, prioridad);
    }

    /**
     * Busca una incidencia por su ID.
     * @param id identificador solicitado
     * @return 200 con la incidencia o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidenciaEnMemoria> obtener(@PathVariable int id) {
        return ResponseEntity.of(servicio.obtener(id));
    }

    /**
     * Crea una incidencia en memoria.
     * @param datos contenido de la incidencia
     * @return 201 con la incidencia creada
     */
    @PostMapping
    public ResponseEntity<IncidenciaEnMemoria> crear(@RequestBody IncidenciaEnMemoria datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos));
    }

    /**
     * Actualiza una incidencia en memoria.
     * @param id identificador solicitado
     * @param datos nuevo contenido
     * @return 200 con la incidencia actualizada o 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<IncidenciaEnMemoria> actualizar(@PathVariable int id,
                                                          @RequestBody IncidenciaEnMemoria datos) {
        return ResponseEntity.of(servicio.actualizar(id, datos));
    }

    /**
     * Elimina una incidencia en memoria.
     * @param id identificador solicitado
     * @return 204 al eliminar o 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        return servicio.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

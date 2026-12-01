package com.ejemplo.helpdesk;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Expone el CRUD persistente y los filtros con DTO y códigos HTTP explícitos.
 *
 * @author Darius Joanito Marinescu
 */
@RestController
@RequestMapping({"/incidencias", "/sesion9/incidencias", "/sesion10/incidencias",
        "/sesion11/incidencias", "/sesion12/incidencias", "/sesion13/incidencias"})
public class IncidenciaController {
    private final IncidenciaService servicio;

    /**
     * Inyecta el servicio de incidencias.
     * @param servicio servicio de incidencias
     */
    public IncidenciaController(IncidenciaService servicio) {
        this.servicio = servicio;
    }

    /**
     * Lista las incidencias con filtros opcionales.
     * @param estado estado opcional
     * @param prioridad prioridad opcional
     * @return 200 con las incidencias coincidentes
     */
    @GetMapping
    public ResponseEntity<List<IncidenciaDTO>> listar(@RequestParam(required = false) String estado,
                                                      @RequestParam(required = false) String prioridad) {
        return ResponseEntity.ok(servicio.listar(estado, prioridad));
    }

    /**
     * Obtiene una incidencia por ID.
     * @param id identificador de la incidencia
     * @return 200 con el DTO o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidenciaDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.of(servicio.obtener(id));
    }

    /**
     * Crea una incidencia. Los identificadores de la URL tienen prioridad sobre los del JSON.
     * @param datos contenido de la incidencia
     * @param tecnicoId identificador opcional del técnico
     * @param categoriaId identificador opcional de la categoría
     * @return 201 con el DTO o 404 si una referencia no existe
     */
    @PostMapping
    public ResponseEntity<IncidenciaDTO> crear(@RequestBody IncidenciaPeticionDTO datos,
                                               @RequestParam(required = false) Long tecnicoId,
                                               @RequestParam(required = false) Long categoriaId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(datos, tecnicoId, categoriaId));
    }

    /**
     * Edita una incidencia existente.
     * @param id identificador de la incidencia
     * @param datos nuevo contenido
     * @param tecnicoId identificador opcional del técnico
     * @param categoriaId identificador opcional de la categoría
     * @return 200 con el DTO actualizado o 404 si falta un recurso
     */
    @PutMapping("/{id}")
    public ResponseEntity<IncidenciaDTO> actualizar(@PathVariable Long id,
                                                    @RequestBody IncidenciaPeticionDTO datos,
                                                    @RequestParam(required = false) Long tecnicoId,
                                                    @RequestParam(required = false) Long categoriaId) {
        return ResponseEntity.of(servicio.actualizar(id, datos, tecnicoId, categoriaId));
    }

    /**
     * Elimina la incidencia indicada.
     * @param id identificador de la incidencia
     * @return 204 al eliminar o 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return servicio.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    /**
     * Filtra las incidencias por estado.
     * @param estado estado solicitado
     * @return 200 con las incidencias coincidentes
     */
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<IncidenciaDTO>> porEstado(@PathVariable String estado) {
        return ResponseEntity.ok(servicio.listar(estado, null));
    }

    /**
     * Filtra las incidencias por prioridad.
     * @param prioridad prioridad solicitado
     * @return 200 con las incidencias coincidentes
     */
    @GetMapping("/prioridad/{prioridad}")
    public ResponseEntity<List<IncidenciaDTO>> porPrioridad(@PathVariable String prioridad) {
        return ResponseEntity.ok(servicio.listar(null, prioridad));
    }

    /**
     * Filtra las incidencias por técnico.
     * @param id técnico solicitado
     * @return 200 con las incidencias coincidentes
     */
    @GetMapping("/tecnico/{id}")
    public ResponseEntity<List<IncidenciaDTO>> porTecnico(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.buscarPorTecnico(id));
    }

    /**
     * Filtra las incidencias por categoría.
     * @param id categoría solicitado
     * @return 200 con las incidencias coincidentes
     */
    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<IncidenciaDTO>> porCategoria(@PathVariable Long id) {
        return ResponseEntity.ok(servicio.buscarPorCategoria(id));
    }

    /**
     * Aplica un filtro combinado de estado y prioridad.
     * @param estado estado solicitado
     * @param prioridad prioridad solicitada
     * @return 200 con las coincidencias que cumplen ambas condiciones
     */
    @GetMapping("/filtro")
    public ResponseEntity<List<IncidenciaDTO>> filtrar(@RequestParam String estado,
                                                       @RequestParam String prioridad) {
        return ResponseEntity.ok(servicio.listar(estado, prioridad));
    }

    /**
     * Devuelve el estado HTTP para una referencia que no existe.
     * @return 404 sin cuerpo
     */
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Void> referenciaInexistente() {
        return ResponseEntity.notFound().build();
    }
}

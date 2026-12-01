package com.ejemplo.helpdesk;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Gestiona las peticiones HTTP de categorias.
 *
 * @author Darius Joanito Marinescu
 */
@RestController
@RequestMapping({"/sesion10/categorias", "/sesion12/categorias"})
public class CategoriaController {
    private final CatalogoService catalogo;
    private final IncidenciaService incidencias;

    /**
     * Inyecta los servicios usados para gestionar categorias.
     * @param catalogo servicio de catálogos
     * @param incidencias servicio de incidencias
     */
    public CategoriaController(CatalogoService catalogo, IncidenciaService incidencias) {
        this.catalogo = catalogo;
        this.incidencias = incidencias;
    }

    /**
     * Lista los registros de categoría.
     * @return 200 con la lista
     */
    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> listar() {
        return ResponseEntity.ok(catalogo.listarCategorias());
    }

    /**
     * Obtiene un registro de categoría por su ID.
     * @param id identificador solicitado
     * @return 200 con el registro o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.of(catalogo.obtenerCategoria(id));
    }

    /**
     * Crea un registro de categoría.
     * @param datos datos de entrada
     * @return 201 con el registro creado
     */
    @PostMapping
    public ResponseEntity<CategoriaDTO> crear(@RequestBody CategoriaDTO datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(catalogo.crearCategoria(datos));
    }

    /**
     * Lista las incidencias asociadas al registro de categoría.
     * @param id identificador solicitado
     * @return 200 con la lista o 404 si no existe
     */
    @GetMapping("/{id}/incidencias")
    public ResponseEntity<List<IncidenciaDTO>> incidencias(@PathVariable Long id) {
        return ResponseEntity.of(incidencias.incidenciasDeLaCategoria(id));
    }

    /**
     * Elimina una categoría que no tenga incidencias.
     * @param id identificador de la categoría
     * @return 204 al eliminar, 404 si no existe o 409 si está en uso
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return catalogo.eliminarCategoria(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    /**
     * Devuelve el estado HTTP si existe una incidencia que usa la categoría.
     * @return 409 sin cuerpo
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Void> categoriaEnUso() {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
}

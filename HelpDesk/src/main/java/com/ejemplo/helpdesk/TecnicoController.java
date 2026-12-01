package com.ejemplo.helpdesk;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Gestiona las peticiones HTTP de tecnicos.
 *
 * @author Darius Joanito Marinescu
 */
@RestController
@RequestMapping({"/sesion10/tecnicos", "/sesion12/tecnicos"})
public class TecnicoController {
    private final CatalogoService catalogo;
    private final IncidenciaService incidencias;

    /**
     * Inyecta los servicios usados para gestionar tecnicos.
     * @param catalogo servicio de catálogos
     * @param incidencias servicio de incidencias
     */
    public TecnicoController(CatalogoService catalogo, IncidenciaService incidencias) {
        this.catalogo = catalogo;
        this.incidencias = incidencias;
    }

    /**
     * Lista los registros de técnico.
     * @return 200 con la lista
     */
    @GetMapping
    public ResponseEntity<List<TecnicoDTO>> listar() {
        return ResponseEntity.ok(catalogo.listarTecnicos());
    }

    /**
     * Obtiene un registro de técnico por su ID.
     * @param id identificador solicitado
     * @return 200 con el registro o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<TecnicoDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.of(catalogo.obtenerTecnico(id));
    }

    /**
     * Crea un registro de técnico.
     * @param datos datos de entrada
     * @return 201 con el registro creado
     */
    @PostMapping
    public ResponseEntity<TecnicoDTO> crear(@RequestBody TecnicoDTO datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(catalogo.crearTecnico(datos));
    }

    /**
     * Lista las incidencias asociadas al registro de técnico.
     * @param id identificador solicitado
     * @return 200 con la lista o 404 si no existe
     */
    @GetMapping("/{id}/incidencias")
    public ResponseEntity<List<IncidenciaDTO>> incidencias(@PathVariable Long id) {
        return ResponseEntity.of(incidencias.incidenciasDelTecnico(id));
    }

    /**
     * Lista las incidencias de un técnico que coinciden con el estado solicitado.
     * @param id identificador del técnico
     * @param estado estado solicitado
     * @return 200 con coincidencias o 404 si el técnico no existe
     */
    @GetMapping("/{id}/incidencias/{estado}")
    public ResponseEntity<List<IncidenciaDTO>> incidenciasPorEstado(@PathVariable Long id,
                                                                    @PathVariable String estado) {
        return ResponseEntity.of(incidencias.incidenciasDelTecnicoPorEstado(id, estado));
    }
}

package com.ejemplo.helpdesk;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Conserva el ejercicio de parámetros de ruta y de consulta de la sesión 5.
 *
 * @author Darius Joanito Marinescu
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    /** Inicializa el controlador. */
    public UsuarioController() {
    }

    /**
     * Muestra los parámetros recibidos en la consulta del usuario.
     * @param id identificador del usuario
     * @param estado estado opcional
     * @param prioridad prioridad opcional
     * @return texto con el ID y los filtros recibidos
     */
    @GetMapping("/{id}/incidencias")
    public String buscarIncidenciasUsuario(
            @PathVariable int id,
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String prioridad) {
        StringBuilder respuesta = new StringBuilder("Incidencias del usuario ").append(id);
        if (estado != null) respuesta.append(" | estado: ").append(estado);
        if (prioridad != null) respuesta.append(" | prioridad: ").append(prioridad);
        if (estado == null && prioridad == null) respuesta.append(" | sin filtros");
        return respuesta.toString();
    }
}

package com.ejemplo.helpdesk;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementa el CRUD en memoria de las sesiones 7 y 8.
 *
 * @author Darius Joanito Marinescu
 */
@Service
public class IncidenciaEnMemoriaService {
    private final List<IncidenciaEnMemoria> incidencias = new ArrayList<>();
    private int siguienteId = 1;

    /** Construye el almacén en memoria inicialmente vacío. */
    public IncidenciaEnMemoriaService() {
    }

    /**
     * Lista las incidencias guardadas durante la ejecución.
     * @param estado estado opcional
     * @param prioridad prioridad opcional
     * @return incidencias coincidentes
     */
    public synchronized List<IncidenciaEnMemoria> listar(String estado, String prioridad) {
        return incidencias.stream()
                .filter(incidencia -> estado == null || estado.equalsIgnoreCase(incidencia.estado()))
                .filter(incidencia -> prioridad == null || prioridad.equalsIgnoreCase(incidencia.prioridad()))
                .toList();
    }

    /**
     * Busca una incidencia por su ID y no por su posición.
     * @param id identificador solicitado
     * @return incidencia si existe
     */
    public synchronized Optional<IncidenciaEnMemoria> obtener(int id) {
        return incidencias.stream().filter(incidencia -> incidencia.id() == id).findFirst();
    }

    /**
     * Crea una incidencia con el siguiente identificador disponible.
     * @param datos contenido de la incidencia
     * @return incidencia creada
     */
    public synchronized IncidenciaEnMemoria crear(IncidenciaEnMemoria datos) {
        IncidenciaEnMemoria nueva = conId(siguienteId++, datos);
        incidencias.add(nueva);
        return nueva;
    }

    /**
     * Reemplaza el contenido de una incidencia y conserva su identificador.
     * @param id identificador solicitado
     * @param datos nuevo contenido
     * @return incidencia editada si existe
     */
    public synchronized Optional<IncidenciaEnMemoria> actualizar(int id, IncidenciaEnMemoria datos) {
        return obtener(id).map(anterior -> {
            IncidenciaEnMemoria actualizada = conId(id, datos);
            incidencias.set(incidencias.indexOf(anterior), actualizada);
            return actualizada;
        });
    }

    /**
     * Elimina una incidencia de la lista.
     * @param id identificador solicitado
     * @return si la incidencia existía
     */
    public synchronized boolean eliminar(int id) {
        return incidencias.removeIf(incidencia -> incidencia.id() == id);
    }

    private IncidenciaEnMemoria conId(int id, IncidenciaEnMemoria datos) {
        return new IncidenciaEnMemoria(id, datos.titulo(), datos.descripcion(),
                datos.prioridad(), datos.estado(), datos.tecnico());
    }
}

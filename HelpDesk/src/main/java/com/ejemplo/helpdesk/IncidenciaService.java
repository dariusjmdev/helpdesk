package com.ejemplo.helpdesk;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Gestiona las incidencias y convierte las entidades en respuestas de la API.
 *
 * @author Darius Joanito Marinescu
 */
@Service
public class IncidenciaService {
    private final IncidenciaRepository incidencias;
    private final TecnicoRepository tecnicos;
    private final CategoriaRepository categorias;

    /**
     * Inyecta los repositorios usados para operar con incidencias.
     * @param incidencias repositorio de incidencias
     * @param tecnicos repositorio de técnicos
     * @param categorias repositorio de categorías
     */
    public IncidenciaService(IncidenciaRepository incidencias, TecnicoRepository tecnicos,
                             CategoriaRepository categorias) {
        this.incidencias = incidencias;
        this.tecnicos = tecnicos;
        this.categorias = categorias;
    }

    /**
     * Lista incidencias y aplica los filtros recibidos.
     * @param estado estado opcional
     * @param prioridad prioridad opcional
     * @return incidencias que cumplen los filtros
     */
    @Transactional(readOnly = true)
    public List<IncidenciaDTO> listar(String estado, String prioridad) {
        String estadoFiltro = normalizar(estado);
        String prioridadFiltro = normalizar(prioridad);
        if (estadoFiltro != null && prioridadFiltro != null) {
            return convertirLista(incidencias.findByEstadoAndPrioridad(estadoFiltro, prioridadFiltro));
        }
        if (estadoFiltro != null) {
            return convertirLista(incidencias.findByEstado(estadoFiltro));
        }
        if (prioridadFiltro != null) {
            return convertirLista(incidencias.findByPrioridad(prioridadFiltro));
        }
        return convertirLista(incidencias.findAll());
    }

    /**
     * Busca una incidencia por su ID.
     * @param id identificador de la incidencia
     * @return DTO si la incidencia existe
     */
    @Transactional(readOnly = true)
    public Optional<IncidenciaDTO> obtener(Long id) {
        return incidencias.findById(id).map(this::convertirADTO);
    }

    /**
     * Busca incidencias por técnico mediante una consulta derivada.
     * @param id identificador del técnico
     * @return incidencias asignadas
     */
    @Transactional(readOnly = true)
    public List<IncidenciaDTO> buscarPorTecnico(Long id) {
        return convertirLista(incidencias.findByTecnicoId(id));
    }

    /**
     * Busca incidencias por categoría mediante una consulta derivada.
     * @param id identificador de la categoría
     * @return incidencias de la categoría
     */
    @Transactional(readOnly = true)
    public List<IncidenciaDTO> buscarPorCategoria(Long id) {
        return convertirLista(incidencias.findByCategoriaId(id));
    }

    /**
     * Recorre la relación inversa del técnico y obtiene sus incidencias.
     * @param id identificador del técnico
     * @return incidencias asociadas si el técnico existe
     */
    @Transactional(readOnly = true)
    public Optional<List<IncidenciaDTO>> incidenciasDelTecnico(Long id) {
        return tecnicos.findById(id).map(tecnico -> convertirLista(tecnico.getIncidencias()));
    }

    /**
     * Busca las incidencias de un técnico que se encuentran en un estado concreto.
     * @param id identificador del técnico
     * @param estado estado solicitado
     * @return incidencias coincidentes si el técnico existe
     */
    @Transactional(readOnly = true)
    public Optional<List<IncidenciaDTO>> incidenciasDelTecnicoPorEstado(Long id, String estado) {
        return tecnicos.findById(id)
                .map(tecnico -> convertirLista(incidencias.findByTecnicoIdAndEstado(id, normalizar(estado))));
    }

    /**
     * Recorre la relación inversa de la categoría y obtiene sus incidencias.
     * @param id identificador de la categoría
     * @return incidencias asociadas si la categoría existe
     */
    @Transactional(readOnly = true)
    public Optional<List<IncidenciaDTO>> incidenciasDeLaCategoria(Long id) {
        return categorias.findById(id).map(categoria -> convertirLista(categoria.getIncidencias()));
    }

    /**
     * Crea una incidencia con un identificador generado por H2.
     * @param datos datos de entrada
     * @param tecnicoId identificador opcional recibido en la URL
     * @param categoriaId identificador opcional recibido en la URL
     * @return incidencia guardada
     * @throws NoSuchElementException si un identificador relacionado no existe
     */
    @Transactional
    public IncidenciaDTO crear(IncidenciaPeticionDTO datos, Long tecnicoId, Long categoriaId) {
        Sesion12Incidencia incidencia = new Sesion12Incidencia();
        aplicarDatos(incidencia, datos, tecnicoId, categoriaId);
        return convertirADTO(incidencias.save(incidencia));
    }

    /**
     * Actualiza los datos de la incidencia identificada en la URL.
     * @param id identificador de la incidencia
     * @param datos datos de entrada
     * @param tecnicoId identificador opcional recibido en la URL
     * @param categoriaId identificador opcional recibido en la URL
     * @return incidencia actualizada si existe
     * @throws NoSuchElementException si un identificador relacionado no existe
     */
    @Transactional
    public Optional<IncidenciaDTO> actualizar(Long id, IncidenciaPeticionDTO datos,
                                               Long tecnicoId, Long categoriaId) {
        return incidencias.findById(id).map(incidencia -> {
            aplicarDatos(incidencia, datos, tecnicoId, categoriaId);
            return convertirADTO(incidencias.save(incidencia));
        });
    }

    /**
     * Elimina una incidencia existente.
     * @param id identificador de la incidencia
     * @return si se encontró y eliminó la incidencia
     */
    @Transactional
    public boolean eliminar(Long id) {
        Optional<Sesion12Incidencia> incidencia = incidencias.findById(id);
        incidencia.ifPresent(incidencias::delete);
        return incidencia.isPresent();
    }

    private void aplicarDatos(Sesion12Incidencia incidencia, IncidenciaPeticionDTO datos,
                              Long tecnicoId, Long categoriaId) {
        Long idCategoria = categoriaId != null ? categoriaId : datos.categoriaId();
        Long idTecnico = tecnicoId != null ? tecnicoId : datos.tecnicoId();
        if (idCategoria != null) {
            incidencia.setCategoria(categorias.findById(idCategoria)
                    .orElseThrow(() -> new NoSuchElementException("Categoría inexistente: " + idCategoria)));
        }
        if (idTecnico != null) {
            incidencia.setTecnico(tecnicos.findById(idTecnico)
                    .orElseThrow(() -> new NoSuchElementException("Técnico inexistente: " + idTecnico)));
        } else if (datos.tecnico() != null && !datos.tecnico().isBlank()) {
            String nombre = datos.tecnico().strip();
            incidencia.setTecnico(tecnicos.findFirstByNombreIgnoreCaseOrderByIdAsc(nombre)
                    .orElseGet(() -> tecnicos.save(new Sesion12Tecnico(nombre, null, null))));
        }
        incidencia.setTitulo(datos.titulo());
        incidencia.setDescripcion(datos.descripcion());
        incidencia.setPrioridad(normalizar(datos.prioridad()));
        incidencia.setEstado(normalizar(datos.estado()));
    }

    private List<IncidenciaDTO> convertirLista(List<Sesion12Incidencia> resultados) {
        return resultados.stream().map(this::convertirADTO).toList();
    }

    private IncidenciaDTO convertirADTO(Sesion12Incidencia incidencia) {
        Sesion12Tecnico tecnico = incidencia.getTecnico();
        Sesion12Categoria categoria = incidencia.getCategoria();
        return new IncidenciaDTO(incidencia.getId(), incidencia.getTitulo(),
                incidencia.getDescripcion(), incidencia.getPrioridad(), incidencia.getEstado(),
                tecnico == null ? null : tecnico.getNombre(),
                categoria == null ? null : categoria.getNombre());
    }

    private String normalizar(String valor) {
        return valor == null ? null : valor.strip().toUpperCase(Locale.ROOT);
    }
}

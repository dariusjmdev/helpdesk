package com.ejemplo.helpdesk;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * CRUD de incidencias y filtros derivados por Spring Data JPA.
 *
 * @author Darius Joanito Marinescu
 */
public interface IncidenciaRepository extends JpaRepository<Sesion12Incidencia, Long> {
    /**
     * Busca incidencias por el estado indicado.
     * @param estado valor usado en la consulta
     * @return incidencias coincidentes
     */
    List<Sesion12Incidencia> findByEstado(String estado);

    /**
     * Busca incidencias por el prioridad indicada.
     * @param prioridad valor usado en la consulta
     * @return incidencias coincidentes
     */
    List<Sesion12Incidencia> findByPrioridad(String prioridad);

    /**
     * Busca incidencias por el técnico indicado.
     * @param tecnicoId valor usado en la consulta
     * @return incidencias coincidentes
     */
    List<Sesion12Incidencia> findByTecnicoId(Long tecnicoId);

    /**
     * Busca incidencias por el categoría indicada.
     * @param categoriaId valor usado en la consulta
     * @return incidencias coincidentes
     */
    List<Sesion12Incidencia> findByCategoriaId(Long categoriaId);

    /**
     * Busca incidencias por el estado y la prioridad indicados.
     * @param estado valor usado en la consulta
     * @param prioridad valor usado en la consulta
     * @return incidencias coincidentes
     */
    List<Sesion12Incidencia> findByEstadoAndPrioridad(String estado, String prioridad);

    /**
     * Busca incidencias por el técnico y el estado indicados.
     * @param tecnicoId valor usado en la consulta
     * @param estado valor usado en la consulta
     * @return incidencias coincidentes
     */
    List<Sesion12Incidencia> findByTecnicoIdAndEstado(Long tecnicoId, String estado);
}

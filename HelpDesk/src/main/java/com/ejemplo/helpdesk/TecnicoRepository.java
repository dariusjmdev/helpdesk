package com.ejemplo.helpdesk;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Acceso a los registros de técnicos mediante Spring Data JPA.
 *
 * @author Darius Joanito Marinescu
 */
public interface TecnicoRepository extends JpaRepository<Sesion12Tecnico, Long> {

    /**
     * Busca un técnico por su nombre cuando la petición usa el formato inicial de HelpDesk.
     * @param nombre nombre del técnico
     * @return primer técnico con ese nombre, si existe
     */
    Optional<Sesion12Tecnico> findFirstByNombreIgnoreCaseOrderByIdAsc(String nombre);
}

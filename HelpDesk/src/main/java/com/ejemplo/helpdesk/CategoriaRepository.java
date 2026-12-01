package com.ejemplo.helpdesk;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acceso a los registros de categorías mediante Spring Data JPA.
 *
 * @author Darius Joanito Marinescu
 */
public interface CategoriaRepository extends JpaRepository<Sesion12Categoria, Long> {
}

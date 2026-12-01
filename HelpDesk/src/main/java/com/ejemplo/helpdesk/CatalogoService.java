package com.ejemplo.helpdesk;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Gestiona los técnicos y las categorías que se usan para clasificar incidencias.
 *
 * @author Darius Joanito Marinescu
 */
@Service
public class CatalogoService {
    private final TecnicoRepository tecnicos;
    private final CategoriaRepository categorias;

    /**
     * Inyecta los repositorios del catálogo.
     * @param tecnicos repositorio de técnicos
     * @param categorias repositorio de categorías
     */
    public CatalogoService(TecnicoRepository tecnicos, CategoriaRepository categorias) {
        this.tecnicos = tecnicos;
        this.categorias = categorias;
    }

    /**
     * Lista los técnicos disponibles.
     * @return técnicos guardados
     */
    public List<TecnicoDTO> listarTecnicos() {
        return tecnicos.findAll().stream().map(this::convertirTecnico).toList();
    }

    /**
     * Busca un técnico por su identificador.
     * @param id identificador del técnico
     * @return técnico si existe
     */
    public Optional<TecnicoDTO> obtenerTecnico(Long id) {
        return tecnicos.findById(id).map(this::convertirTecnico);
    }

    /**
     * Guarda un técnico con ID generado.
     * @param datos datos del nuevo técnico
     * @return técnico guardado
     */
    public TecnicoDTO crearTecnico(TecnicoDTO datos) {
        return convertirTecnico(tecnicos.save(new Sesion12Tecnico(datos.nombre(), datos.email(), datos.especialidad())));
    }

    /**
     * Lista las categorías disponibles.
     * @return categorías guardadas
     */
    public List<CategoriaDTO> listarCategorias() {
        return categorias.findAll().stream().map(this::convertirCategoria).toList();
    }

    /**
     * Busca una categoría por su identificador.
     * @param id identificador de la categoría
     * @return categoría si existe
     */
    public Optional<CategoriaDTO> obtenerCategoria(Long id) {
        return categorias.findById(id).map(this::convertirCategoria);
    }

    /**
     * Guarda una categoría con ID generado.
     * @param datos datos de la nueva categoría
     * @return categoría guardada
     */
    public CategoriaDTO crearCategoria(CategoriaDTO datos) {
        return convertirCategoria(categorias.save(new Sesion12Categoria(datos.nombre(), datos.descripcion())));
    }

    /**
     * Elimina una categoría siempre que pueda conservar las relaciones de las incidencias.
     * @param id identificador de la categoría
     * @return si se eliminó la categoría
     * @throws org.springframework.dao.DataIntegrityViolationException si la categoría tiene incidencias
     */
    @Transactional
    public boolean eliminarCategoria(Long id) {
        Optional<Sesion12Categoria> categoria = categorias.findById(id);
        if (categoria.isPresent()) {
            categorias.delete(categoria.get());
        }
        return categoria.isPresent();
    }

    private TecnicoDTO convertirTecnico(Sesion12Tecnico tecnico) {
        return new TecnicoDTO(tecnico.getId(), tecnico.getNombre(), tecnico.getEmail(), tecnico.getEspecialidad());
    }

    private CategoriaDTO convertirCategoria(Sesion12Categoria categoria) {
        return new CategoriaDTO(categoria.getId(), categoria.getNombre(), categoria.getDescripcion());
    }
}

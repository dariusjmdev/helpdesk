package com.ejemplo.helpdesk;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * Incidencia persistente y lado propietario de sus relaciones.
 *
 * @author Darius Joanito Marinescu
 */
@Entity
@Table(name = "incidencia")
public class Sesion12Incidencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String descripcion;
    private String prioridad;
    private String estado;

    @ManyToOne
    @JoinColumn(name = "tecnico_id")
    private Sesion12Tecnico tecnico;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Sesion12Categoria categoria;

    /** Constructor requerido por JPA. */
    protected Sesion12Incidencia() {
    }

    /**
     * Consulta el atributo id.
     * @return identificador generado
     */
    public Long getId() {
        return id;
    }

    /**
     * Consulta el atributo titulo.
     * @return título
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Cambia el atributo titulo.
     * @param titulo título
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Consulta el atributo descripcion.
     * @return descripción
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Cambia el atributo descripcion.
     * @param descripcion descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Consulta el atributo prioridad.
     * @return prioridad
     */
    public String getPrioridad() {
        return prioridad;
    }

    /**
     * Cambia el atributo prioridad.
     * @param prioridad prioridad
     */
    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    /**
     * Consulta el atributo estado.
     * @return estado
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Cambia el atributo estado.
     * @param estado estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Consulta el atributo tecnico.
     * @return técnico asignado
     */
    public Sesion12Tecnico getTecnico() {
        return tecnico;
    }

    /**
     * Cambia el atributo tecnico.
     * @param tecnico técnico asignado
     */
    public void setTecnico(Sesion12Tecnico tecnico) {
        this.tecnico = tecnico;
    }

    /**
     * Consulta el atributo categoria.
     * @return categoría
     */
    public Sesion12Categoria getCategoria() {
        return categoria;
    }

    /**
     * Cambia el atributo categoria.
     * @param categoria categoría
     */
    public void setCategoria(Sesion12Categoria categoria) {
        this.categoria = categoria;
    }
}

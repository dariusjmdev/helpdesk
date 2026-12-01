package com.ejemplo.helpdesk;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que clasifica las incidencias.
 *
 * @author Darius Joanito Marinescu
 */
@Entity
@Table(name = "categoria")
public class Sesion12Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String descripcion;

    @JsonIgnore
    @OneToMany(mappedBy = "categoria")
    private List<Sesion12Incidencia> incidencias = new ArrayList<>();

    /** Constructor requerido por JPA. */
    protected Sesion12Categoria() {
    }

    /**
     * Construye un registro pendiente de guardar.
     * @param nombre nombre
     * @param descripcion descripción
     */
    public Sesion12Categoria(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    /**
     * Consulta el atributo id.
     * @return identificador generado
     */
    public Long getId() {
        return id;
    }

    /**
     * Consulta el atributo nombre.
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Consulta el atributo descripcion.
     * @return descripción
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Consulta el atributo incidencias.
     * @return incidencias asociadas
     */
    public List<Sesion12Incidencia> getIncidencias() {
        return incidencias;
    }
}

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
 * Entidad que representa a un técnico de soporte.
 *
 * @author Darius Joanito Marinescu
 */
@Entity
@Table(name = "tecnico")
public class Sesion12Tecnico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String email;
    private String especialidad;

    @JsonIgnore
    @OneToMany(mappedBy = "tecnico")
    private List<Sesion12Incidencia> incidencias = new ArrayList<>();

    /** Constructor requerido por JPA. */
    protected Sesion12Tecnico() {
    }

    /**
     * Construye un registro pendiente de guardar.
     * @param nombre nombre
     * @param email correo electrónico
     * @param especialidad especialidad
     */
    public Sesion12Tecnico(String nombre, String email, String especialidad) {
        this.nombre = nombre;
        this.email = email;
        this.especialidad = especialidad;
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
     * Consulta el atributo email.
     * @return correo electrónico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Consulta el atributo especialidad.
     * @return especialidad
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Consulta el atributo incidencias.
     * @return incidencias asociadas
     */
    public List<Sesion12Incidencia> getIncidencias() {
        return incidencias;
    }
}

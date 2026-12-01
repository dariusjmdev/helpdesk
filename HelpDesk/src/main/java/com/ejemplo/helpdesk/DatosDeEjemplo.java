package com.ejemplo.helpdesk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Carga los técnicos, las categorías y las incidencias del ejercicio al iniciar una base nueva.
 *
 * @author Darius Joanito Marinescu
 */
@Component
public class DatosDeEjemplo implements CommandLineRunner {
    private final TecnicoRepository tecnicos;
    private final CategoriaRepository categorias;
    private final IncidenciaRepository incidencias;
    private final IncidenciaService servicio;

    /**
     * Inyecta los repositorios y el servicio de alta de incidencias.
     * @param tecnicos repositorio de técnicos
     * @param categorias repositorio de categorías
     * @param incidencias repositorio de incidencias
     * @param servicio servicio de incidencias
     */
    public DatosDeEjemplo(TecnicoRepository tecnicos, CategoriaRepository categorias,
                         IncidenciaRepository incidencias, IncidenciaService servicio) {
        this.tecnicos = tecnicos;
        this.categorias = categorias;
        this.incidencias = incidencias;
        this.servicio = servicio;
    }

    /**
     * Carga el conjunto inicial si las tablas del proyecto están vacías.
     * @param args argumentos de inicio de la aplicación
     */
    @Override
    @Transactional
    public void run(String... args) {
        if (tecnicos.count() > 0 || categorias.count() > 0 || incidencias.count() > 0) {
            return;
        }
        Long ana = tecnicos.save(new Sesion12Tecnico("Ana López", "ana@helpdesk.com", "Sistemas")).getId();
        Long luis = tecnicos.save(new Sesion12Tecnico("Luis Martín", "luis@helpdesk.com", "Redes")).getId();

        Long hardware = categorias.save(new Sesion12Categoria("Hardware", "Equipos físicos")).getId();
        Long software = categorias.save(new Sesion12Categoria("Software", "Aplicaciones y sistemas")).getId();
        Long redes = categorias.save(new Sesion12Categoria("Redes", "Conectividad y comunicaciones")).getId();

        crear("Monitor sin imagen", "El monitor del aula no muestra imagen",
                "ALTA", "ABIERTA", ana, hardware);
        crear("Error de correo", "El cliente de correo no puede iniciar sesión",
                "ALTA", "ABIERTA", ana, software);
        crear("Conexión Wi-Fi inestable", "La red inalámbrica se desconecta en el pasillo",
                "MEDIA", "ABIERTA", luis, redes);
        crear("Actualización pendiente", "Hay una aplicación pendiente de actualizar",
                "BAJA", "CERRADA", luis, software);
        crear("Teclado roto", "Algunas teclas han dejado de responder",
                "MEDIA", "CERRADA", ana, hardware);
    }

    private void crear(String titulo, String descripcion, String prioridad, String estado,
                       Long tecnico, Long categoria) {
        servicio.crear(new IncidenciaPeticionDTO(titulo, descripcion, prioridad, estado,
                tecnico, categoria, null), null, null);
    }
}

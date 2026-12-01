package com.ejemplo.helpdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación Spring Boot.
 *
 * @author Darius Joanito Marinescu
 */
@SpringBootApplication
public class HelpdeskApplication {
    /** Inicializa la configuración de HelpDesk. */
    public HelpdeskApplication() {
    }

    /**
     * Inicia el servidor Spring Boot.
     * @param args argumentos de inicio
     */
    public static void main(String[] args) {
        SpringApplication.run(HelpdeskApplication.class, args);
    }
}

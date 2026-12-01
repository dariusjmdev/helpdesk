package com.ejemplo.helpdesk;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone las rutas introductorias de HelpDesk.
 *
 * @author Darius Joanito Marinescu
 */
@RestController
public class HolaController {
    /** Inicializa el controlador. */
    public HolaController() {
    }

    /**
     * Devuelve el saludo inicial.
     * @return saludo de HelpDesk
     */
    @GetMapping("/hola")
    public String hola() {
        return "Hola desde HelpDesk";
    }

    /**
     * Presenta el servicio de soporte.
     * @return mensaje de bienvenida
     */
    @GetMapping("/helpdesk")
    public String helpdesk() {
        return "Bienvenido a HelpDesk";
    }

    /**
     * Indica que el servicio está funcionando.
     * @return estado textual de HelpDesk
     */
    @GetMapping("/estado")
    public String estado() {
        return "HelpDesk funcionando correctamente";
    }
}

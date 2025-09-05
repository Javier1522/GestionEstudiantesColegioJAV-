package edu.colegio.gestionestudiantes.config;

import org.glassfish.jersey.server.ResourceConfig;
import jakarta.ws.rs.ApplicationPath;

/**
 * Configuración de la aplicación JAX-RS.
 * Mapea todos los recursos REST bajo /api
 */
@ApplicationPath("/api")
public class ApiApplication extends ResourceConfig {
    public ApiApplication() {
        // Indica a Jersey dónde escanear las clases @Path, @Provider, etc.
        packages("edu.colegio.gestionestudiantes");
        // Habilita validación
        property("jersey.config.beanValidation.enableOutputValidationErrorEntity.server", true);
    }
}

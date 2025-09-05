package edu.colegio.gestionestudiantes.dto;

import java.time.OffsetDateTime;

/** Representa un error estandarizado para respuestas JSON. */
public class ApiError {
    public String mensaje;
    public String detalle;
    public int status;
    public OffsetDateTime timestamp = OffsetDateTime.now();

    public ApiError() {}

    public ApiError(String mensaje, String detalle, int status) {
        this.mensaje = mensaje;
        this.detalle = detalle;
        this.status = status;
    }
}

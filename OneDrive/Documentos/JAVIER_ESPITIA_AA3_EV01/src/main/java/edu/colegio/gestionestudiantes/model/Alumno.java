package edu.colegio.gestionestudiantes.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entidad de dominio que representa a un Alumno.
 * Se utiliza Bean Validation para aplicar restricciones.
 */
public class Alumno {
    private Long id;

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 80, message = "El nombre no debe exceder 80 caracteres.")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio.")
    @Size(max = 80, message = "El apellido no debe exceder 80 caracteres.")
    private String apellido;

    @Email(message = "Correo inválido.")
    @Size(max = 120, message = "El correo no debe exceder 120 caracteres.")
    private String correo;

    public Alumno() {}

    public Alumno(Long id, String nombre, String apellido, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}

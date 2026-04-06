package es.uji.ei1027.cursesmuntanya.model;

import java.time.LocalDate;

public class Voluntario {

    private int idVoluntario;
    private String nombre;
    private String email;
    private LocalDate fechaNacimiento;

    public Voluntario() {
    }

    public Voluntario(int idVoluntario, String nombre, String email, LocalDate fechaNacimiento) {
        this.idVoluntario = idVoluntario;
        this.nombre = nombre;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getIdVoluntario() {
        return idVoluntario;
    }

    public void setIdVoluntario(int idVoluntario) {
        this.idVoluntario = idVoluntario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Voluntario{" +
                "idVoluntario=" + idVoluntario +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }
}

package es.uji.ei1027.cursesmuntanya.model;

import java.time.LocalTime;

public class RegistroTiempo {

    private int idPuntoDeControl;
    private int idCarrera;
    private int idInscripcion;
    private LocalTime tiempo;
    private String comentarios;

    public RegistroTiempo() {
    }

    public RegistroTiempo(int idPuntoDeControl, int idCarrera, int idInscripcion, LocalTime tiempo, String comentarios) {
        this.idPuntoDeControl = idPuntoDeControl;
        this.idCarrera = idCarrera;
        this.idInscripcion = idInscripcion;
        this.tiempo = tiempo;
        this.comentarios = comentarios;
    }

    public int getIdPuntoDeControl() {
        return idPuntoDeControl;
    }

    public void setIdPuntoDeControl(int idPuntoDeControl) {
        this.idPuntoDeControl = idPuntoDeControl;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public LocalTime getTiempo() {
        return tiempo;
    }

    public void setTiempo(LocalTime tiempo) {
        this.tiempo = tiempo;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    @Override
    public String toString() {
        return "RegistroTiempo{" +
                "idPuntoDeControl=" + idPuntoDeControl +
                ", idCarrera=" + idCarrera +
                ", idInscripcion=" + idInscripcion +
                ", tiempo=" + tiempo +
                ", comentarios='" + comentarios + '\'' +
                '}';
    }
}

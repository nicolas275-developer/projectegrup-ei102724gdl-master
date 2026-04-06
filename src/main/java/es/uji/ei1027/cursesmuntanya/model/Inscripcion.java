package es.uji.ei1027.cursesmuntanya.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Inscripcion {
    private int idInscripcion;
    private String numFederado;
    private int anyo;
    private int idCarrera;
    private LocalTime tiempoMeta;
    private LocalDate fechaInscripcion;
    private int dorsal;
    public Inscripcion() {
    }

    public Inscripcion(int idInscripcion, String numFederado, int anyo, int idCarrera, LocalTime tiempoMeta, LocalDate fechaInscripcion, int dorsal) {
        this.idInscripcion = idInscripcion;
        this.numFederado = numFederado;
        this.anyo = anyo;
        this.idCarrera = idCarrera;
        this.tiempoMeta = tiempoMeta;
        this.fechaInscripcion = fechaInscripcion;
        this.dorsal = dorsal;
    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public String getNumFederado() {
        return numFederado;
    }

    public void setNumFederado(String numFederado) {
        this.numFederado = numFederado;
    }

    public int getAnyo() {
        return anyo;
    }

    public void setAnyo(int anyo) {
        this.anyo = anyo;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public LocalTime getTiempoMeta() {
        return tiempoMeta;
    }

    public void setTiempoMeta(LocalTime tiempoMeta) {
        this.tiempoMeta = tiempoMeta;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    @Override
    public String toString() {
        return "Inscripcion{" +
                "idInscripcion=" + idInscripcion +
                ", numFederado='" + numFederado + '\'' +
                ", anyo=" + anyo +
                ", idCarrera=" + idCarrera +
                ", dorsal=" + dorsal +  // <-- AÑADIR
                ", tiempoMeta=" + tiempoMeta +
                ", fechaInscripcion=" + fechaInscripcion +
                '}';
    }

}

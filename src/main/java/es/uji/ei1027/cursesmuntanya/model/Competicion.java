package es.uji.ei1027.cursesmuntanya.model;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.time.LocalTime;

public class Competicion {
    private int idCompeticion;
    private String codigoPromotor;

    private String nombre;
    private String puntoInicio;
    private String puntoFin;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaCelebracion;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaInicioInscripciones;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaFinInscripciones;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaRecogidaDorsal;

    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    private LocalTime horaRecogidaDorsal;



    public Competicion() {
    }

    public Competicion(int idCompeticion, String codigoPromotor, String nombre, String puntoInicio, String puntoFin,
                       LocalDate fechaCelebracion, LocalDate fechaInicioInscripciones, LocalDate fechaFinInscripciones) {
        this.idCompeticion = idCompeticion;
        this.codigoPromotor = codigoPromotor;
        this.nombre = nombre;
        this.puntoInicio = puntoInicio;
        this.puntoFin = puntoFin;
        this.fechaCelebracion = fechaCelebracion;
        this.fechaInicioInscripciones = fechaInicioInscripciones;
        this.fechaFinInscripciones = fechaFinInscripciones;
    }

    public int getIdCompeticion() {
        return idCompeticion;
    }

    public void setIdCompeticion(int idCompeticion) {
        this.idCompeticion = idCompeticion;
    }

    public String getCodigoPromotor() {
        return codigoPromotor;
    }

    public void setCodigoPromotor(String codigoPromotor) {
        this.codigoPromotor = codigoPromotor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuntoInicio() {
        return puntoInicio;
    }

    public void setPuntoInicio(String puntoInicio) {
        this.puntoInicio = puntoInicio;
    }

    public String getPuntoFin() {
        return puntoFin;
    }

    public void setPuntoFin(String puntoFin) {
        this.puntoFin = puntoFin;
    }

    public LocalDate getFechaCelebracion() {
        return fechaCelebracion;
    }

    public void setFechaCelebracion(LocalDate fechaCelebracion) {
        this.fechaCelebracion = fechaCelebracion;
    }

    public LocalDate getFechaInicioInscripciones() {
        return fechaInicioInscripciones;
    }

    public void setFechaInicioInscripciones(LocalDate fechaInicioInscripciones) {
        this.fechaInicioInscripciones = fechaInicioInscripciones;
    }

    public LocalDate getFechaFinInscripciones() {
        return fechaFinInscripciones;
    }

    public void setFechaFinInscripciones(LocalDate fechaFinInscripciones) {
        this.fechaFinInscripciones = fechaFinInscripciones;
    }
    public LocalDate getFechaRecogidaDorsal() {
        return fechaRecogidaDorsal;
    }

    public void setFechaRecogidaDorsal(LocalDate fechaRecogidaDorsal) {
        this.fechaRecogidaDorsal = fechaRecogidaDorsal;
    }

    public LocalTime getHoraRecogidaDorsal() {
        return horaRecogidaDorsal;
    }

    public void setHoraRecogidaDorsal(LocalTime horaRecogidaDorsal) {
        this.horaRecogidaDorsal = horaRecogidaDorsal;
    }


    @Override
    public String toString() {
        return "Competicion{" +
                "idCompeticion=" + idCompeticion +
                ", codigoPromotor='" + codigoPromotor + '\'' +
                ", nombre='" + nombre + '\'' +
                ", puntoInicio='" + puntoInicio + '\'' +
                ", puntoFin='" + puntoFin + '\'' +
                ", fechaCelebracion=" + fechaCelebracion +
                ", fechaInicioInscripciones=" + fechaInicioInscripciones +
                ", fechaFinInscripciones=" + fechaFinInscripciones +
                ", fechaRecogidaDorsal=" + fechaRecogidaDorsal + ", horaRecogidaDorsal=" + horaRecogidaDorsal +
                '}';
    }

}

package es.uji.ei1027.cursesmuntanya.model;

public class Aportacion {
    private int id_sponsor;
    private int id_competicion;
    private Double cantidad;

    public Aportacion(int id_sponsor, int id_competicion, Double cantidad) {
        this.id_sponsor = id_sponsor;
        this.id_competicion = id_competicion;
        this.cantidad = cantidad;
    }

    public Aportacion() {
    }

    public int getId_sponsor() {
        return id_sponsor;
    }

    public void setId_sponsor(int id_sponsor) {
        this.id_sponsor = id_sponsor;
    }

    public int getId_competicion() {
        return id_competicion;
    }

    public void setId_competicion(int id_competicion) {
        this.id_competicion = id_competicion;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }
}


package es.uji.ei1027.cursesmuntanya.model;

public class Ayuda {

    private int id_voluntario;
    private int id_competicion;

    public Ayuda() {
    }

    public Ayuda(int id_voluntario, int id_competicion) {
        this.id_voluntario = id_voluntario;
        this.id_competicion = id_competicion;
    }

    public int getId_voluntario() {
        return id_voluntario;
    }

    public void setId_voluntario(int id_voluntario) {
        this.id_voluntario = id_voluntario;
    }

    public int getId_competicion() {
        return id_competicion;
    }

    public void setId_competicion(int id_competicion) {
        this.id_competicion = id_competicion;
    }
}

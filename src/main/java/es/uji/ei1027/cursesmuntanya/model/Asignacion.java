package es.uji.ei1027.cursesmuntanya.model;

public class Asignacion {

    private int id_punto_control;
    private int id_carrera;
    private int id_voluntario;

    public Asignacion() {
    }

    public Asignacion(int id_punto_control, int id_carrera, int id_voluntario) {
        this.id_punto_control = id_punto_control;
        this.id_carrera = id_carrera;
        this.id_voluntario = id_voluntario;
    }

    public int getId_punto_control() {
        return id_punto_control;
    }

    public void setId_punto_control(int id_punto_control) {
        this.id_punto_control = id_punto_control;
    }

    public int getId_carrera() {
        return id_carrera;
    }

    public void setId_carrera(int id_carrera) {
        this.id_carrera = id_carrera;
    }

    public int getId_voluntario() {
        return id_voluntario;
    }

    public void setId_voluntario(int id_voluntario) {
        this.id_voluntario = id_voluntario;
    }
}

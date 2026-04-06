package es.uji.ei1027.cursesmuntanya.model;

public class Carrera {
    private int idCarrera;
    private int idCompeticion;
    private double distancia;
    private String ruta;
    private int elevacion;
    private int edadMinima;
    private Complejidad complejidad;
    private Genero genero;

    public Carrera() {
    }

    public Carrera(int idCarrera, int idCompeticion, double distancia, String ruta,
                   int elevacion, int edadMinima, Complejidad complejidad, Genero genero) {
        this.idCarrera = idCarrera;
        this.idCompeticion = idCompeticion;
        this.distancia = distancia;
        this.ruta = ruta;
        this.elevacion = elevacion;
        this.edadMinima = edadMinima;
        this.complejidad = complejidad;
        this.genero = genero;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public int getIdCompeticion() {
        return idCompeticion;
    }

    public void setIdCompeticion(int idCompeticion) {
        this.idCompeticion = idCompeticion;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public int getElevacion() {
        return elevacion;
    }

    public void setElevacion(int elevacion) {
        this.elevacion = elevacion;
    }

    public int getEdadMinima() {
        return edadMinima;
    }

    public void setEdadMinima(int edadMinima) {
        this.edadMinima = edadMinima;
    }

    public Complejidad getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(Complejidad complejidad) {
        this.complejidad = complejidad;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Carrera{" +
                "idCarrera=" + idCarrera +
                ", idCompeticion=" + idCompeticion +
                ", distancia=" + distancia +
                ", ruta='" + ruta + '\'' +
                ", elevacion=" + elevacion +
                ", edadMinima=" + edadMinima +
                ", complejidad=" + complejidad +
                ", genero=" + genero +
                '}';
    }
}

package es.uji.ei1027.cursesmuntanya.model;

public class PuntoDeControl {

    private int idPuntoDeControl;
    private int idCarrera;
    private double longitud;
    private double latitud;
    private String nombre;

    public PuntoDeControl() {
    }

    public PuntoDeControl(int idPuntoDeControl, int idCarrera, double longitud, double latitud, String nombre) {
        this.idPuntoDeControl = idPuntoDeControl;
        this.idCarrera = idCarrera;
        this.longitud = longitud;
        this.latitud = latitud;
        this.nombre = nombre;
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

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "PuntoDeControl{" +
                "idPuntoDeControl=" + idPuntoDeControl +
                ", idCarrera=" + idCarrera +
                ", longitud=" + longitud +
                ", latitud=" + latitud +
                '}';
    }
}

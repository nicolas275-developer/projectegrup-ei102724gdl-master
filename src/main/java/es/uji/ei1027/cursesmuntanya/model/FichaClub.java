package es.uji.ei1027.cursesmuntanya.model;

public class FichaClub {
    private String nombre;
    private String numFederado;
    private String codigoClub;
    private int anyo;

    public FichaClub() {
    }

    public FichaClub(String nombre, String numFederado, String codigoClub, int anyo) {
        this.nombre = nombre;
        this.numFederado = numFederado;
        this.codigoClub = codigoClub;
        this.anyo = anyo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumFederado() {
        return numFederado;
    }

    public void setNumFederado(String numFederado) {
        this.numFederado = numFederado;
    }

    public String getCodigoClub() {
        return codigoClub;
    }

    public void setCodigoClub(String codigoClub) {
        this.codigoClub = codigoClub;
    }

    public int getAnyo() {
        return anyo;
    }

    public void setAnyo(int anyo) {
        this.anyo = anyo;
    }

    @Override
    public String toString() {
        return "FichaClub{" +
                "nombre='" + nombre + '\'' +
                ", numFederado='" + numFederado + '\'' +
                ", codigoClub='" + codigoClub + '\'' +
                ", anyo=" + anyo +
                '}';
    }
}

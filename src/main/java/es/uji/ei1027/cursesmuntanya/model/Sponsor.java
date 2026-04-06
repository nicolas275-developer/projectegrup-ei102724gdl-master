package es.uji.ei1027.cursesmuntanya.model;

public class Sponsor {
    private int idSponsor;
    private String nombre;
    private String logo;

    public Sponsor() {
    }

    public Sponsor(int idSponsor, String nombre, String logo) {
        this.idSponsor = idSponsor;
        this.nombre = nombre;
        this.logo = logo;
    }

    public int getIdSponsor() {
        return idSponsor;
    }

    public void setIdSponsor(int idSponsor) {
        this.idSponsor = idSponsor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    @Override
    public String toString() {
        return "Sponsor{" +
                "idSponsor=" + idSponsor +
                ", nombre='" + nombre + '\'' +
                ", logo='" + logo + '\'' +
                '}';
    }
}

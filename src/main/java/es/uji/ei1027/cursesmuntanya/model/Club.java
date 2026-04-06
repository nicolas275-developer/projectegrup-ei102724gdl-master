package es.uji.ei1027.cursesmuntanya.model;

public class Club {
    private String nombrePromotor;  // clave primaria y FK a PROMOTOR
    private String nombre;          // nombre del club
    private String poblacion;
    private String pais;
    private String personaContacto;
    private String correoContacto;

    public Club() {
    }

    public Club(String nombrePromotor, String nombre, String poblacion, String pais, String personaContacto, String correoContacto) {
        this.nombrePromotor = nombrePromotor;
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.pais = pais;
        this.personaContacto = personaContacto;
        this.correoContacto = correoContacto;
    }

    public String getNombrePromotor() {
        return nombrePromotor;
    }

    public void setNombrePromotor(String nombrePromotor) {
        this.nombrePromotor = nombrePromotor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(String poblacion) {
        this.poblacion = poblacion;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getPersonaContacto() {
        return personaContacto;
    }

    public void setPersonaContacto(String personaContacto) {
        this.personaContacto = personaContacto;
    }

    public String getCorreoContacto() {
        return correoContacto;
    }

    public void setCorreoContacto(String correoContacto) {
        this.correoContacto = correoContacto;
    }

    @Override
    public String toString() {
        return "Club{" +
                "nombrePromotor='" + nombrePromotor + '\'' +
                ", nombre='" + nombre + '\'' +
                ", poblacion='" + poblacion + '\'' +
                ", pais='" + pais + '\'' +
                ", personaContacto='" + personaContacto + '\'' +
                ", correoContacto='" + correoContacto + '\'' +
                '}';
    }
}

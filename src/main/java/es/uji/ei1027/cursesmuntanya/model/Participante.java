package es.uji.ei1027.cursesmuntanya.model;

public class Participante {
    private String numFederado;
    private String nombre;
    private String email;
    private String telefono;
    private String codigoPostal;
    private String provincia;
    private String nacionalidad;
    private int edad;
    private Genero genero;

    public Participante() {
    }

    public Participante(String numFederado, String nombre, String email, String telefono, String codigoPostal, String provincia, String nacionalidad, int edad, Genero genero) {
        this.numFederado = numFederado;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.codigoPostal = codigoPostal;
        this.provincia = provincia;
        this.nacionalidad = nacionalidad;
        this.edad = edad;
        this.genero = genero;
    }

    public String getNumFederado() {
        return numFederado;
    }

    public void setNumFederado(String numFederado) {
        this.numFederado = numFederado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Participante{" +
                "numFederado='" + numFederado + '\'' +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", codigoPostal='" + codigoPostal + '\'' +
                ", provincia='" + provincia + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", edad=" + edad +
                ", genero='" + genero + '\'' +
                '}';
    }
}
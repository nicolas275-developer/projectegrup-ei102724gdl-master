package es.uji.ei1027.cursesmuntanya.model;

public class UserDetails {
    String username;
    String password;
    String rol;
    private String numFederado;
    private String nombre;



    public String getUsername() {

        return username;
    }

    public void setUsername(String username) {

        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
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


}
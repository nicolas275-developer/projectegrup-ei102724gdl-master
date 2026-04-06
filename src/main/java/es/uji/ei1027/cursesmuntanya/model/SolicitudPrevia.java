package es.uji.ei1027.cursesmuntanya.model;

import java.time.LocalDate;

public class SolicitudPrevia {
    private int idSolicitud;
    private String nombrePromotor;
    private String nombre;
    private EstadoSolicitud estadoSolicitud;
    private LocalDate fechaAprobacion;
    private String motivo;
    private String personaContacto;
    private String mailEmpresaContacto;

    public SolicitudPrevia() {
    }

    public SolicitudPrevia(int idSolicitud, String nombrePromotor, String nombre, EstadoSolicitud estadoSolicitud,
                           LocalDate fechaAprobacion, String motivo, String personaContacto, String mailEmpresaContacto) {
        this.idSolicitud = idSolicitud;
        this.nombrePromotor = nombrePromotor;
        this.nombre = nombre;
        this.estadoSolicitud = estadoSolicitud;
        this.fechaAprobacion = fechaAprobacion;
        this.motivo = motivo;
        this.personaContacto = personaContacto;
        this.mailEmpresaContacto = mailEmpresaContacto;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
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

    public EstadoSolicitud getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(EstadoSolicitud estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public LocalDate getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(LocalDate fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getPersonaContacto() {
        return personaContacto;
    }

    public void setPersonaContacto(String personaContacto) {
        this.personaContacto = personaContacto;
    }

    public String getMailEmpresaContacto() {
        return mailEmpresaContacto;
    }

    public void setMailEmpresaContacto(String mailEmpresaContacto) {
        this.mailEmpresaContacto = mailEmpresaContacto;
    }

    @Override
    public String toString() {
        return "SolicitudPrevia{" +
                "idSolicitud=" + idSolicitud +
                ", nombrePromotor='" + nombrePromotor + '\'' +
                ", nombre='" + nombre + '\'' +
                ", estadoSolicitud=" + estadoSolicitud +
                ", fechaAprobacion=" + fechaAprobacion +
                ", motivo='" + motivo + '\'' +
                ", personaContacto='" + personaContacto + '\'' +
                ", mailEmpresaContacto='" + mailEmpresaContacto + '\'' +
                '}';
    }
}

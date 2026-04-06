package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.EstadoSolicitud;
import es.uji.ei1027.cursesmuntanya.model.SolicitudPrevia;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class SolicitudPreviaRowMapper implements RowMapper<SolicitudPrevia> {
    @Override
    public SolicitudPrevia mapRow(ResultSet rs, int rowNum) throws SQLException {
        SolicitudPrevia solicitud = new SolicitudPrevia();
        solicitud.setIdSolicitud(rs.getInt("id_solicitud"));
        solicitud.setNombrePromotor(rs.getString("nombre_promotor"));
        solicitud.setNombre(rs.getString("nombre"));
        solicitud.setEstadoSolicitud(EstadoSolicitud.valueOf(rs.getString("estado_solicitud")));
        solicitud.setFechaAprobacion(rs.getObject("fecha_aprobacion", LocalDate.class));
        solicitud.setMotivo(rs.getString("motivo"));
        solicitud.setPersonaContacto(rs.getString("persona_contacto"));
        solicitud.setMailEmpresaContacto(rs.getString("mail_empresa_contacto"));
        return solicitud;
    }
}

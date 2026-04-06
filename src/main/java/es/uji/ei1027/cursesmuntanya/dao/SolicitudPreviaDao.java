package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.SolicitudPrevia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class SolicitudPreviaDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addSolicitudPrevia(SolicitudPrevia solicitud) {
        jdbcTemplate.update("INSERT INTO SOLICITUD_PREVIA (nombre_promotor, nombre, estado_solicitud, fecha_aprobacion, motivo, persona_contacto, mail_empresa_contacto) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)",
                solicitud.getNombrePromotor(), solicitud.getNombre(), solicitud.getEstadoSolicitud().name(),
                solicitud.getFechaAprobacion(), solicitud.getMotivo(), solicitud.getPersonaContacto(),
                solicitud.getMailEmpresaContacto());
    }

    public void deleteSolicitudPrevia(int idSolicitud) {
        jdbcTemplate.update("DELETE FROM SOLICITUD_PREVIA WHERE id_solicitud=?", idSolicitud);
    }

    public void updateSolicitudPrevia(SolicitudPrevia solicitud) {
        jdbcTemplate.update("UPDATE SOLICITUD_PREVIA SET nombre_promotor=?, nombre=?, estado_solicitud=?, fecha_aprobacion=?, motivo=?, persona_contacto=?, mail_empresa_contacto=? WHERE id_solicitud=?",
                solicitud.getNombrePromotor(), solicitud.getNombre(), solicitud.getEstadoSolicitud().name(),
                solicitud.getFechaAprobacion(), solicitud.getMotivo(), solicitud.getPersonaContacto(),
                solicitud.getMailEmpresaContacto(), solicitud.getIdSolicitud());
    }

    public SolicitudPrevia getSolicitudPrevia(int idSolicitud) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM SOLICITUD_PREVIA WHERE id_solicitud = ?",
                    new SolicitudPreviaRowMapper(), idSolicitud);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<SolicitudPrevia> getSolicitudesPrevias() {
        try {
            return jdbcTemplate.query("SELECT * FROM SOLICITUD_PREVIA", new SolicitudPreviaRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

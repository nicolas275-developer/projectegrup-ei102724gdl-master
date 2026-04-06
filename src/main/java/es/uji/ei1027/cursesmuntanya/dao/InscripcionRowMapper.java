package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Inscripcion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class InscripcionRowMapper implements RowMapper<Inscripcion> {
    @Override
    public Inscripcion mapRow(ResultSet rs, int rowNum) throws SQLException {
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setIdInscripcion(rs.getInt("id_inscripcion"));
        inscripcion.setNumFederado(rs.getString("num_federado"));
        inscripcion.setAnyo(rs.getInt("anyo"));
        inscripcion.setIdCarrera(rs.getInt("id_carrera"));
        inscripcion.setTiempoMeta(rs.getObject("tiempo_meta", LocalTime.class));
        inscripcion.setFechaInscripcion(rs.getObject("fecha_inscripcion", LocalDate.class));
        inscripcion.setDorsal(rs.getInt("dorsal"));
        return inscripcion;
    }
}

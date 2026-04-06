package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.RegistroTiempo;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;

public class RegistroTiempoRowMapper implements RowMapper<RegistroTiempo> {
    @Override
    public RegistroTiempo mapRow(ResultSet rs, int rowNum) throws SQLException {
        RegistroTiempo reg = new RegistroTiempo();
        reg.setIdPuntoDeControl(rs.getInt("id_punto_control"));
        reg.setIdCarrera(rs.getInt("id_carrera"));
        reg.setIdInscripcion(rs.getInt("id_inscripcion"));
        reg.setTiempo(rs.getObject("tiempo", LocalTime.class));
        reg.setComentarios(rs.getString("comentarios"));
        return reg;
    }
}

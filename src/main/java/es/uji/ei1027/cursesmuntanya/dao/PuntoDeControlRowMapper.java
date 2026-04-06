package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.PuntoDeControl;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PuntoDeControlRowMapper implements RowMapper<PuntoDeControl> {
    @Override
    public PuntoDeControl mapRow(ResultSet rs, int rowNum) throws SQLException {
        PuntoDeControl puntoDeControl = new PuntoDeControl();
        puntoDeControl.setIdPuntoDeControl(rs.getInt("id_punto_control"));
        puntoDeControl.setIdCarrera(rs.getInt("id_carrera"));
        puntoDeControl.setLongitud(rs.getDouble("longitud"));
        puntoDeControl.setLatitud(rs.getDouble("latitud"));
        puntoDeControl.setNombre(rs.getString("nombre"));
        return puntoDeControl;
    }
}

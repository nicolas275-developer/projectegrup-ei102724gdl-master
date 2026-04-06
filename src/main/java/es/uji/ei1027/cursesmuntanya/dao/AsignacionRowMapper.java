package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Asignacion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AsignacionRowMapper implements RowMapper<Asignacion> {
    @Override
    public Asignacion mapRow(ResultSet rs, int rowNum) throws SQLException {
        Asignacion asignacion = new Asignacion();
        asignacion.setId_punto_control(rs.getInt("id_punto_control"));
        asignacion.setId_carrera(rs.getInt("id_carrera"));
        asignacion.setId_voluntario(rs.getInt("id_voluntario"));
        return asignacion;
    }
}

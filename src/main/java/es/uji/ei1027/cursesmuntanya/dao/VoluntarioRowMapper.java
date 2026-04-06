package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Voluntario;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class VoluntarioRowMapper implements RowMapper<Voluntario> {
    @Override
    public Voluntario mapRow(ResultSet rs, int rowNum) throws SQLException {
        Voluntario voluntario = new Voluntario();
        voluntario.setIdVoluntario(rs.getInt("id_voluntario"));
        voluntario.setNombre(rs.getString("nombre"));
        voluntario.setEmail(rs.getString("email"));
        voluntario.setFechaNacimiento(rs.getObject("fecha_nacimiento", LocalDate.class));
        return voluntario;
    }
}

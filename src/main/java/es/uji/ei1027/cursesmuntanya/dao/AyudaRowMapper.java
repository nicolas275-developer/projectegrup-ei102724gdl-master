package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Ayuda;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AyudaRowMapper implements RowMapper<Ayuda> {

    @Override
    public Ayuda mapRow(ResultSet rs, int rowNum) throws SQLException {
        Ayuda ayuda = new Ayuda();
        ayuda.setId_voluntario(rs.getInt("id_voluntario"));
        ayuda.setId_competicion(rs.getInt("id_competicion"));
        return ayuda;
    }
}

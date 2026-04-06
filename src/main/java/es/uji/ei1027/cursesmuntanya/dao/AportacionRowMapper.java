package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Aportacion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AportacionRowMapper implements RowMapper<Aportacion> {
    @Override
    public Aportacion mapRow(ResultSet rs, int rowNum) throws SQLException {
        Aportacion aportacion = new Aportacion();
        aportacion.setId_sponsor(rs.getInt("id_sponsor"));
        aportacion.setId_competicion(rs.getInt("id_competicion"));
        aportacion.setCantidad(rs.getDouble("cantidad"));
        return aportacion;
    }
}


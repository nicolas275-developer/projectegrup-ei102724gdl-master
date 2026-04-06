package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Club;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ClubRowMapper implements RowMapper<Club> {
    @Override
    public Club mapRow(ResultSet rs, int rowNum) throws SQLException {
        Club club = new Club();
        club.setNombrePromotor(rs.getString("nombre_promotor"));
        club.setNombre(rs.getString("nombre"));
        club.setPoblacion(rs.getString("poblacion"));
        club.setPais(rs.getString("pais"));
        club.setPersonaContacto(rs.getString("persona_contacto"));
        club.setCorreoContacto(rs.getString("correo_contacto"));
        return club;
    }
}

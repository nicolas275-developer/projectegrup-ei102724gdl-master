package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.FichaClub;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class FichaClubRowMapper implements RowMapper<FichaClub> {
    @Override
    public FichaClub mapRow(ResultSet rs, int rowNum) throws SQLException {
        FichaClub fichaClub = new FichaClub();
        fichaClub.setNombre(rs.getString("nombre"));
        fichaClub.setNumFederado(rs.getString("num_federado"));
        fichaClub.setCodigoClub(rs.getString("codigo_club"));
        fichaClub.setAnyo(rs.getInt("anyo"));
        return fichaClub;
    }
}

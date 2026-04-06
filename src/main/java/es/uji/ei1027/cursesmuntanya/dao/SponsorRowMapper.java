package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Sponsor;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SponsorRowMapper implements RowMapper<Sponsor> {
    @Override
    public Sponsor mapRow(ResultSet rs, int rowNum) throws SQLException {
        Sponsor sponsor = new Sponsor();
        sponsor.setIdSponsor(rs.getInt("id_sponsor"));
        sponsor.setNombre(rs.getString("nombre"));
        sponsor.setLogo(rs.getString("logo"));
        return sponsor;
    }
}

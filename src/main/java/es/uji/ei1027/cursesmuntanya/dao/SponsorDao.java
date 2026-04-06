package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Sponsor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class SponsorDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addSponsor(Sponsor sponsor) {
        jdbcTemplate.update("INSERT INTO SPONSOR (nombre, logo) VALUES (?, ?)",
                sponsor.getNombre(), sponsor.getLogo());
    }

    public void deleteSponsor(int idSponsor) {
        jdbcTemplate.update("DELETE FROM SPONSOR WHERE id_sponsor=?", idSponsor);
    }

    public void updateSponsor(Sponsor sponsor) {
        jdbcTemplate.update("UPDATE SPONSOR SET nombre=?, logo=? WHERE id_sponsor=?",
                sponsor.getNombre(), sponsor.getLogo(), sponsor.getIdSponsor());
    }

    public Sponsor getSponsor(int idSponsor) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM SPONSOR WHERE id_sponsor = ?",
                    new SponsorRowMapper(), idSponsor);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Sponsor> getSponsors() {
        try {
            return jdbcTemplate.query("SELECT * FROM SPONSOR", new SponsorRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

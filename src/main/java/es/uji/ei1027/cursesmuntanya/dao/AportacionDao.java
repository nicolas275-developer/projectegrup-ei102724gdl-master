package es.uji.ei1027.cursesmuntanya.dao;


import es.uji.ei1027.cursesmuntanya.model.Aportacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AportacionDao {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }


    public void addAportacion(Aportacion aportacion) {
        jdbcTemplate.update("INSERT INTO APORTACION VALUES(?, ?, ?)",
                aportacion.getId_sponsor(), aportacion.getId_competicion(), aportacion.getCantidad());
    }

    public void deleteAportacion(int idSponsor, int idCompeticion) {
        jdbcTemplate.update("DELETE FROM APORTACION WHERE id_sponsor=? AND id_competicion=?", idSponsor, idCompeticion);
    }

    public void updateAportacion(Aportacion aportacion) {
        jdbcTemplate.update("UPDATE APORTACION SET cantidad=? WHERE id_sponsor=? AND id_competicion=?",
                aportacion.getCantidad(), aportacion.getId_sponsor(), aportacion.getId_competicion());
    }

    public Aportacion getAportacion(int idSponsor, int idCompeticion) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM APORTACION WHERE id_sponsor=? AND id_competicion=?",
                    new AportacionRowMapper(), idSponsor, idCompeticion);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Aportacion> getAportacions() {
        try {
            return jdbcTemplate.query("SELECT * FROM APORTACION", new AportacionRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Ayuda;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AyudaDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addAyuda(Ayuda ayuda) {
        jdbcTemplate.update("INSERT INTO AYUDA VALUES(?, ?)",
                ayuda.getId_voluntario(), ayuda.getId_competicion());
    }

    public void deleteAyuda(int idVoluntario, int idCompeticion) {
        jdbcTemplate.update("DELETE FROM AYUDA WHERE id_voluntario=? AND id_competicion=?",
                idVoluntario, idCompeticion);
    }

    public Ayuda getAyuda(int idVoluntario, int idCompeticion) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM AYUDA WHERE id_voluntario=? AND id_competicion=?",
                    new AyudaRowMapper(), idVoluntario, idCompeticion);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Ayuda> getAyudas() {
        try {
            return jdbcTemplate.query("SELECT * FROM AYUDA", new AyudaRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Promotor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PromotorDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addPromotor(Promotor promotor) {
        jdbcTemplate.update("INSERT INTO PROMOTOR (nombre) VALUES (?)",
                promotor.getIdPromotor());
    }

    public void deletePromotor(String idPromotor) {
        jdbcTemplate.update("DELETE FROM PROMOTOR WHERE nombre=?", idPromotor);
    }

    public void updatePromotor(Promotor promotor, String antiguoId) {
        jdbcTemplate.update("UPDATE PROMOTOR SET nombre=? WHERE nombre=?",
                promotor.getIdPromotor(), antiguoId);
    }

    public Promotor getPromotor(String idPromotor) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM PROMOTOR WHERE nombre = ?",
                    new PromotorRowMapper(), idPromotor);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Promotor> getPromotores() {
        try {
            return jdbcTemplate.query("SELECT * FROM PROMOTOR", new PromotorRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

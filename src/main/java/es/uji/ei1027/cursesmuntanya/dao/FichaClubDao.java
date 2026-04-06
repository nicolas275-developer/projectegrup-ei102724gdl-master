package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.FichaClub;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class FichaClubDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addFichaClub(FichaClub fichaClub) {
        jdbcTemplate.update("INSERT INTO FICHACLUB (nombre, num_federado, codigo_club, anyo) VALUES(?, ?, ?, ?)",
                fichaClub.getNombre(), fichaClub.getNumFederado(), fichaClub.getCodigoClub(), fichaClub.getAnyo());
    }

    public void deleteFichaClub(String numFederado, int anyo) {
        jdbcTemplate.update("DELETE FROM FICHACLUB WHERE num_federado=? AND anyo=?", numFederado, anyo);
    }

    public void updateFichaClub(FichaClub fichaClub) {
        jdbcTemplate.update("UPDATE FICHACLUB SET nombre=?, codigo_club=? WHERE num_federado=? AND anyo=?",
                fichaClub.getNombre(), fichaClub.getCodigoClub(), fichaClub.getNumFederado(), fichaClub.getAnyo());
    }

    public FichaClub getFichaClub(String numFederado, int anyo) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM FICHACLUB WHERE num_federado = ? AND anyo = ?",
                    new FichaClubRowMapper(), numFederado, anyo);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<FichaClub> getFichasClub() {
        try {
            return jdbcTemplate.query("SELECT * FROM FICHACLUB", new FichaClubRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
    public FichaClub getFichaClubByNumFederado(String numFederado) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM FICHACLUB WHERE num_federado = ? ORDER BY anyo DESC LIMIT 1",
                    new FichaClubRowMapper(),
                    numFederado
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

}
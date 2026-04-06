package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Club;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ClubDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addClub(Club club) {
        jdbcTemplate.update("INSERT INTO PROMOTOR(nombre) VALUES(?)", club.getNombrePromotor());
        jdbcTemplate.update("INSERT INTO CLUB(nombre_promotor, nombre, poblacion, pais, persona_contacto, correo_contacto) " +
                        "VALUES(?, ?, ?, ?, ?, ?)",
                club.getNombrePromotor(), club.getNombre(), club.getPoblacion(),
                club.getPais(), club.getPersonaContacto(), club.getCorreoContacto());
    }

    public void deleteClub(String nombrePromotor) {
        jdbcTemplate.update("DELETE FROM CLUB WHERE nombre_promotor=?", nombrePromotor);
    }

    public void updateClub(Club club) {
        jdbcTemplate.update("UPDATE CLUB SET nombre=?, poblacion=?, pais=?, persona_contacto=?, correo_contacto=? WHERE nombre_promotor=?",
                club.getNombre(), club.getPoblacion(), club.getPais(),
                club.getPersonaContacto(), club.getCorreoContacto(), club.getNombrePromotor());
    }

    public Club getClub(String nombrePromotor) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM CLUB WHERE nombre_promotor = ?",
                    new ClubRowMapper(), nombrePromotor);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Club> getClubs() {
        try {
            return jdbcTemplate.query("SELECT * FROM CLUB", new ClubRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

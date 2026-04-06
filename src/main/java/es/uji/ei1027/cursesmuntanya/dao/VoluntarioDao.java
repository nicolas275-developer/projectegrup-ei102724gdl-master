package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Voluntario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class VoluntarioDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addVoluntario(Voluntario voluntario) {
        jdbcTemplate.update("INSERT INTO VOLUNTARIO (nombre, email, fecha_nacimiento) VALUES (?, ?, ?)",
                voluntario.getNombre(), voluntario.getEmail(), voluntario.getFechaNacimiento());
    }

    public void deleteVoluntario(int idVoluntario) {
        jdbcTemplate.update("DELETE FROM VOLUNTARIO WHERE id_voluntario=?", idVoluntario);
    }

    public void updateVoluntario(Voluntario voluntario) {
        jdbcTemplate.update("UPDATE VOLUNTARIO SET nombre=?, email=?, fecha_nacimiento=? WHERE id_voluntario=?",
                voluntario.getNombre(), voluntario.getEmail(), voluntario.getFechaNacimiento(), voluntario.getIdVoluntario());
    }

    public Voluntario getVoluntario(int idVoluntario) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM VOLUNTARIO WHERE id_voluntario=?",
                    new VoluntarioRowMapper(), idVoluntario);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Voluntario> getVoluntarios() {
        try {
            return jdbcTemplate.query("SELECT * FROM VOLUNTARIO", new VoluntarioRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

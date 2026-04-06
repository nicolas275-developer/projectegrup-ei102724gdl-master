package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Asignacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AsignacionDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addAsignacion(Asignacion asignacion) {
        jdbcTemplate.update("INSERT INTO ASIGNACION VALUES(?, ?, ?)",
                asignacion.getId_punto_control(),
                asignacion.getId_carrera(),
                asignacion.getId_voluntario());
    }

    public void deleteAsignacion(int idPuntoControl, int idCarrera, int idVoluntario) {
        jdbcTemplate.update("DELETE FROM ASIGNACION WHERE id_punto_control=? AND id_carrera=? AND id_voluntario=?",
                idPuntoControl, idCarrera, idVoluntario);
    }

    public Asignacion getAsignacion(int idPuntoControl, int idCarrera, int idVoluntario) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM ASIGNACION WHERE id_punto_control=? AND id_carrera=? AND id_voluntario=?",
                    new AsignacionRowMapper(), idPuntoControl, idCarrera, idVoluntario);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Asignacion> getAsignacions() {
        try {
            return jdbcTemplate.query("SELECT * FROM ASIGNACION", new AsignacionRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

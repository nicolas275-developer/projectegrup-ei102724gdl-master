package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.PuntoDeControl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PuntoDeControlDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addPuntoDeControl(PuntoDeControl puntoDeControl) {
        jdbcTemplate.update("INSERT INTO PUNTO_CONTROL (id_carrera, longitud, latitud, nombre) VALUES (?, ?, ?, ?)",
                puntoDeControl.getIdCarrera(), puntoDeControl.getLongitud(), puntoDeControl.getLatitud(), puntoDeControl.getNombre());
    }

    public void deletePuntoDeControl(int idPuntoDeControl, int idCarrera) {
        jdbcTemplate.update("DELETE FROM PUNTO_CONTROL WHERE id_punto_control=? AND id_carrera=?",
                idPuntoDeControl, idCarrera);
    }

    public void updatePuntoDeControl(PuntoDeControl puntoDeControl) {
        jdbcTemplate.update("UPDATE PUNTO_CONTROL SET longitud=?, latitud=?, nombre=? WHERE id_punto_control=? AND id_carrera=?",
                puntoDeControl.getLongitud(), puntoDeControl.getLatitud(), puntoDeControl.getNombre(),
                puntoDeControl.getIdPuntoDeControl(), puntoDeControl.getIdCarrera());
    }

    public PuntoDeControl getPuntoDeControl(int idPuntoDeControl, int idCarrera) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM PUNTO_CONTROL WHERE id_punto_control=? AND id_carrera=?",
                    new PuntoDeControlRowMapper(), idPuntoDeControl, idCarrera);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<PuntoDeControl> getPuntosDeControl() {
        try {
            return jdbcTemplate.query("SELECT * FROM PUNTO_CONTROL", new PuntoDeControlRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    public void deleteByCarrera(int idCarrera) {
        String sql = "DELETE FROM punto_control WHERE id_carrera = ?";
        jdbcTemplate.update(sql, idCarrera);
    }

    public List<PuntoDeControl> getPuntosDeCarrera(int idCarrera) {
        try {
            return jdbcTemplate.query("SELECT * FROM PUNTO_CONTROL WHERE id_carrera = ?", new PuntoDeControlRowMapper(), idCarrera);
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    public boolean existsByCarreraAndNombre(int idCarrera, String nombre) {
        String sql = "SELECT COUNT(*) FROM PUNTO_CONTROL WHERE id_carrera = ? AND LOWER(nombre) = LOWER(?)";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, idCarrera, nombre);
        return count != null && count > 0;
    }


}

package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Carrera;
import es.uji.ei1027.cursesmuntanya.model.Inscripcion;
import es.uji.ei1027.cursesmuntanya.model.PuntoDeControl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Repository
public class CarreraDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addCarrera(Carrera carrera) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO CARRERA(id_competicion, distancia, ruta, elevacion, edad_minima, complejidad, genero) " +
                            "VALUES (?, ?, ?, ?, ?, ?::complejidad_enum, ?::genero_enum)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setInt(1, carrera.getIdCompeticion());
            ps.setDouble(2, carrera.getDistancia());
            ps.setString(3, carrera.getRuta());
            ps.setInt(4, carrera.getElevacion());
            ps.setInt(5, carrera.getEdadMinima());
            ps.setString(6, carrera.getComplejidad().name());
            ps.setString(7, carrera.getGenero().name());
            return ps;
        }, keyHolder);

        // ✅ Extraer solo el id_carrera de entre todas las keys devueltas
        Map<String, Object> keys = keyHolder.getKeys();
        if (keys != null && keys.containsKey("id_carrera")) {
            carrera.setIdCarrera((Integer) keys.get("id_carrera"));
        } else {
            throw new IllegalStateException("No se pudo obtener el id_carrera generado.");
        }
    }




    public void deleteCarrera(int idCarrera) {
        jdbcTemplate.update("DELETE FROM CARRERA WHERE id_carrera=?", idCarrera);
    }

    public void updateCarrera(Carrera carrera) {
        jdbcTemplate.update("UPDATE CARRERA SET id_competicion=?, distancia=?, ruta=?, elevacion=?, edad_minima=?, complejidad=?::complejidad_enum, genero=?::genero_enum WHERE id_carrera=?",
                carrera.getIdCompeticion(),
                carrera.getDistancia(),
                carrera.getRuta(),
                carrera.getElevacion(),
                carrera.getEdadMinima(),
                carrera.getComplejidad().name(),
                carrera.getGenero().name(),
                carrera.getIdCarrera());

    }

    public Carrera getCarrera(int idCarrera) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM CARRERA WHERE id_carrera = ?",
                    new CarreraRowMapper(), idCarrera);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Carrera> getCarreras() {
        try {
            return jdbcTemplate.query("SELECT * FROM CARRERA", new CarreraRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
    public List<Carrera> getCarrerasPorCompeticion(int idCompeticion) {
        String sql = "SELECT * FROM CARRERA WHERE id_competicion = ?";
        return jdbcTemplate.query(sql, new Object[]{idCompeticion}, new CarreraRowMapper());
    }

    public List<PuntoDeControl> getPuntosDeControl(int idCarrera) {
        String sql = "SELECT * FROM PUNTO_CONTROL WHERE id_carrera = ?";
        return jdbcTemplate.query(sql, new Object[]{idCarrera}, new PuntoDeControlRowMapper());
    }

    public boolean existeCarreraRuta(String ruta, int idCarrera) {
        String sql = "SELECT COUNT(*) FROM carrera WHERE ruta = ? AND id_carrera != ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, ruta, idCarrera);
        return count != null && count > 0;
    }


}

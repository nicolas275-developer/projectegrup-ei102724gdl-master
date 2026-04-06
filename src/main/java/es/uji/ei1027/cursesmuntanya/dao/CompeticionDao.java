package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Competicion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CompeticionDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addCompeticion(Competicion competicion) {
        jdbcTemplate.update("INSERT INTO competicion (codigo_promotor, nombre, punto_inicio, punto_fin, " +
                        "fecha_celebracion, fecha_inicio_inscripciones, fecha_fin_inscripciones, " +
                        "fecha_recogida_dorsal, hora_recogida_dorsal) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                competicion.getCodigoPromotor(),
                competicion.getNombre(),
                competicion.getPuntoInicio(),
                competicion.getPuntoFin(),
                competicion.getFechaCelebracion(),
                competicion.getFechaInicioInscripciones(),
                competicion.getFechaFinInscripciones(),
                competicion.getFechaRecogidaDorsal(),
                competicion.getHoraRecogidaDorsal());
    }


    public void deleteCompeticion(int idCompeticion) {
        jdbcTemplate.update("DELETE FROM COMPETICION WHERE id_competicion=?", idCompeticion);
    }

    public void updateCompeticion(Competicion competicion) {
        jdbcTemplate.update("UPDATE competicion SET codigo_promotor = ?, nombre = ?, punto_inicio = ?, punto_fin = ?, " +
                        "fecha_celebracion = ?, fecha_inicio_inscripciones = ?, fecha_fin_inscripciones = ?, " +
                        "fecha_recogida_dorsal = ?, hora_recogida_dorsal = ? " +
                        "WHERE id_competicion = ?",
                competicion.getCodigoPromotor(),
                competicion.getNombre(),
                competicion.getPuntoInicio(),
                competicion.getPuntoFin(),
                competicion.getFechaCelebracion(),
                competicion.getFechaInicioInscripciones(),
                competicion.getFechaFinInscripciones(),
                competicion.getFechaRecogidaDorsal(),
                competicion.getHoraRecogidaDorsal(),
                competicion.getIdCompeticion());
    }


    public Competicion getCompeticion(int idCompeticion) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM COMPETICION WHERE id_competicion = ?",
                    new CompeticionRowMapper(), idCompeticion);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Competicion> getCompeticiones() {
        try {
            return jdbcTemplate.query("SELECT * FROM COMPETICION", new CompeticionRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
    public List<Competicion> getCompeticionesActivas() {
        String sql = "SELECT * FROM competicion WHERE fecha_celebracion > CURRENT_DATE  ORDER BY fecha_celebracion";
        return jdbcTemplate.query(sql, new CompeticionRowMapper());
    }
    public List<Competicion> getCompeticionesFinalizadasConResultados() {
        String sql = "SELECT DISTINCT cp.* FROM competicion cp " +
                "JOIN carrera c ON cp.id_competicion = c.id_competicion " +
                "JOIN inscripcion i ON c.id_carrera = i.id_carrera " +
                "WHERE cp.fecha_celebracion < CURRENT_DATE AND i.tiempo_meta IS NOT NULL";
        return jdbcTemplate.query(sql, new CompeticionRowMapper());
    }

    public List<Competicion> getCompeticionesPromotor(String promotor) {
        try {
            String sql = "SELECT * FROM competicion WHERE codigo_promotor = ?";
            return jdbcTemplate.query(sql, new CompeticionRowMapper(), promotor);
        }catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }

    }

    public boolean existeCompeticionNombre(String nombre, int idCompeticion) {
        String sql = "SELECT COUNT(*) FROM competicion WHERE nombre = ? AND id_competicion != ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, nombre, idCompeticion);
        return count != null && count > 0;
    }
    public List<Competicion> getCompeticionesEnVivo() {
        String sql = "SELECT * FROM competicion WHERE fecha_celebracion = CURRENT_DATE";
        return jdbcTemplate.query(sql, new CompeticionRowMapper());
    }


}

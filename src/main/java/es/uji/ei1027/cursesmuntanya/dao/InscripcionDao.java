package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Inscripcion;
import es.uji.ei1027.cursesmuntanya.model.Participante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InscripcionDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    // Añade nueva inscripción a la base de datos
    public void addInscripcion(Inscripcion inscripcion) {
        jdbcTemplate.update(
                "INSERT INTO INSCRIPCION (num_federado, anyo, id_carrera, tiempo_meta, fecha_inscripcion, dorsal) " +
                        "VALUES (?, ?, ?, ?, ?, ?)",
                inscripcion.getNumFederado(),
                inscripcion.getAnyo(),
                inscripcion.getIdCarrera(),
                inscripcion.getTiempoMeta(),
                inscripcion.getFechaInscripcion(),
                inscripcion.getDorsal()  // nuevo campo
        );
    }
    public int getUltimoDorsalParaCarrera(int idCarrera) {
        String sql = "SELECT MAX(dorsal) FROM inscripcion WHERE id_carrera = ?";
        Integer maxDorsal = jdbcTemplate.queryForObject(sql, Integer.class, idCarrera);
        return (maxDorsal != null) ? maxDorsal : 0;
    }

    // Borra una inscripción de la base de datos
    public void deleteInscripcion(int idInscripcion) {
        jdbcTemplate.update("DELETE FROM INSCRIPCION WHERE id_inscripcion=?", idInscripcion);
    }

    // Actualiza una inscripción en la base de datos
    public void updateInscripcion(Inscripcion inscripcion) {
        jdbcTemplate.update("UPDATE INSCRIPCION SET num_federado=?, anyo=?, id_carrera=?, tiempo_meta=?, fecha_inscripcion=? " +
                        "WHERE id_inscripcion=?",
                inscripcion.getNumFederado(), inscripcion.getAnyo(), inscripcion.getIdCarrera(),
                inscripcion.getTiempoMeta(), inscripcion.getFechaInscripcion(), inscripcion.getIdInscripcion());
    }

    // Recupre una inscripción si le pasamos el id
    public Inscripcion getInscripcion(int idInscripcion) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM INSCRIPCION WHERE id_inscripcion = ?",
                    new InscripcionRowMapper(), idInscripcion);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    // Obtiene todas las inscripciones asociadas a un federado
    public List<Inscripcion> getInscripcionesPorFederado(String numFederado) {
        try {
            return jdbcTemplate.query("SELECT * FROM Inscripcion WHERE num_federado = ?",
                    new InscripcionRowMapper(), numFederado);
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    // Obtiene todas las carreras ya celebradas que tienen resultados disponibles
    public List<Map<String, Object>> getCarrerasConResultados() {
        String sql = "SELECT DISTINCT c.id_carrera, c.ruta AS nombre_carrera, cp.fecha_celebracion AS fecha FROM inscripcion i JOIN carrera c ON i.id_carrera = c.id_carrera JOIN competicion cp ON c.id_competicion = cp.id_competicion WHERE i.tiempo_meta IS NOT NULL AND cp.fecha_celebracion < CURRENT_DATE ORDER BY cp.fecha_celebracion DESC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Map<String, Object> m = new HashMap<>();
            m.put("idCarrera", rs.getInt("id_carrera"));
            m.put("nombreCarrera", rs.getString("nombre_carrera"));
            m.put("fecha", rs.getDate("fecha").toLocalDate());
            return m;
        });
    }

    // Obtiene todos los puntos de control de una determinada inscripcion
    public List<Map<String, Object>> getRegistroPasosPorInscripcion(int idInscripcion) {
        String sql = "SELECT pt.km, pc.nombre, pc.latitud, pc.longitud, rt.tiempo, rt.comentarios FROM registro_tiempo rt JOIN punto_control pc ON rt.id_punto_control = pc.id_punto_control AND rt.id_carrera = pc.id_carrera JOIN carrera ca ON rt.id_carrera = ca.id_carrera JOIN (SELECT id_punto_control, id_carrera, ROUND(SQRT(POWER(latitud::numeric - 0, 2) + POWER(longitud::numeric - 0, 2)), 2) AS km FROM punto_control) pt ON pt.id_punto_control = pc.id_punto_control AND pt.id_carrera = pc.id_carrera WHERE rt.id_inscripcion = ? ORDER BY rt.tiempo";

        return jdbcTemplate.query(sql, new Object[]{idInscripcion}, (rs, rowNum) -> {
            Map<String, Object> m = new HashMap<>();
            m.put("km", rs.getDouble("km"));
            m.put("latitud", rs.getDouble("latitud"));
            m.put("longitud", rs.getDouble("longitud"));
            m.put("tiempo", rs.getTime("tiempo").toString());
            m.put("comentarios", rs.getString("comentarios"));
            m.put("nombre", rs.getString("nombre"));
            return m;
        });
    }

    // Obtiene todos los resultados de una carrera concreta
    public List<Map<String, Object>> getResultadosCarrera(int idCarrera) {
        String sql = "SELECT i.id_inscripcion, i.num_federado, p.nombre, i.tiempo_meta FROM inscripcion i JOIN participante p ON i.num_federado = p.num_federado WHERE i.id_carrera = ? AND i.tiempo_meta IS NOT NULL ORDER BY i.tiempo_meta ";

        return jdbcTemplate.query(sql, new Object[]{idCarrera}, (rs, rowNum) -> {
            Map<String, Object> m = new HashMap<>();
            m.put("numFederado", rs.getString("num_federado"));
            m.put("nombre", rs.getString("nombre"));
            m.put("tiempoMeta", rs.getTime("tiempo_meta").toString());
            m.put("idInscripcion", rs.getInt("id_inscripcion"));
            return m;
        });
    }

    // Obtiene los reusltados personales de un federado
    public List<Map<String, Object>> getMisResultadosSinPosicion(String numFederado) {
        String sql = "SELECT i.id_inscripcion, i.id_carrera, i.tiempo_meta, cp.nombre AS nombre_competicion, cp.fecha_celebracion, c.ruta AS nombre_carrera FROM inscripcion i JOIN carrera c ON i.id_carrera = c.id_carrera JOIN competicion cp ON c.id_competicion = cp.id_competicion WHERE i.num_federado = ? AND i.tiempo_meta IS NOT NULL AND cp.fecha_celebracion < CURRENT_DATE ORDER BY cp.fecha_celebracion DESC";
        return jdbcTemplate.query(sql, new Object[]{numFederado}, (rs, rowNum) -> {
            Map<String, Object> result = new HashMap<>();
            result.put("idInscripcion", rs.getInt("id_inscripcion"));
            result.put("idCarrera", rs.getInt("id_carrera"));
            result.put("nombreCarrera", rs.getString("nombre_carrera"));
            result.put("nombreCompeticion", rs.getString("nombre_competicion"));
            result.put("fecha", rs.getDate("fecha_celebracion").toLocalDate());
            result.put("tiempoMeta", rs.getTime("tiempo_meta").toString());
            return result;
        });
    }

    // Obtiene la posición en una determinada carrera
    public int getPosicionDelUsuarioEnCarrera(int idCarrera, String tiempoMeta) {
        String sql = "SELECT COUNT(*) FROM inscripcion " +
                "WHERE id_carrera = ? AND tiempo_meta IS NOT NULL AND tiempo_meta < CAST(? AS TIME)";
        Integer count = jdbcTemplate.queryForObject(sql, new Object[]{idCarrera, tiempoMeta}, Integer.class);
        return count + 1;
    }
    public boolean carreraTieneResultados(int idCarrera) {
        String sql = "SELECT COUNT(*) FROM inscripcion WHERE id_carrera = ? AND tiempo_meta IS NOT NULL";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, idCarrera);
        return count != null && count > 0;
    }

    public List<Participante> getInscritos(int idCarrera){
        String sql = "SELECT p.* FROM INSCRIPCION i JOIN participante p ON i.num_federado = p.num_federado WHERE i.id_carrera = ?";
        return jdbcTemplate.query(sql, new Object[]{idCarrera}, new ParticipanteRowMapper());
    }

    public List<Inscripcion> getInscripcionesCarrera(int idCarrera) {
        String sql = "SELECT * FROM inscripcion WHERE id_carrera = ?";
        return jdbcTemplate.query(sql, new Object[]{idCarrera}, new InscripcionRowMapper());
    }
    public Inscripcion getUltimaInscripcionPorFederado(String numFederado) {
        String sql = "SELECT * FROM INSCRIPCION WHERE num_federado = ? ORDER BY id_inscripcion DESC LIMIT 1";
        try {
            return jdbcTemplate.queryForObject(sql, new InscripcionRowMapper(), numFederado);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }





}


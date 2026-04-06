package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.RegistroTiempo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RegistroTiempoDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addRegistroTiempo(RegistroTiempo registroTiempo) {
        jdbcTemplate.update("INSERT INTO REGISTRO_TIEMPO (id_punto_control, id_carrera, id_inscripcion, tiempo, comentarios) " +
                        "VALUES (?, ?, ?, ?, ?)",
                registroTiempo.getIdPuntoDeControl(),
                registroTiempo.getIdCarrera(),
                registroTiempo.getIdInscripcion(),
                registroTiempo.getTiempo(),
                registroTiempo.getComentarios());
    }

    public void deleteRegistroTiempo(int idPuntoControl, int idCarrera, int idInscripcion) {
        jdbcTemplate.update("DELETE FROM REGISTRO_TIEMPO WHERE id_punto_control=? AND id_carrera=? AND id_inscripcion=?",
                idPuntoControl, idCarrera, idInscripcion);
    }

    public void updateRegistroTiempo(RegistroTiempo registroTiempo) {
        jdbcTemplate.update("UPDATE REGISTRO_TIEMPO SET tiempo=?, comentarios=? WHERE id_punto_control=? AND id_carrera=? AND id_inscripcion=?",
                registroTiempo.getTiempo(), registroTiempo.getComentarios(),
                registroTiempo.getIdPuntoDeControl(), registroTiempo.getIdCarrera(), registroTiempo.getIdInscripcion());
    }

    public RegistroTiempo getRegistroTiempo(int idPuntoControl, int idCarrera, int idInscripcion) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM REGISTRO_TIEMPO WHERE id_punto_control=? AND id_carrera=? AND id_inscripcion=?",
                    new RegistroTiempoRowMapper(), idPuntoControl, idCarrera, idInscripcion);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<RegistroTiempo> getRegistrosTiempo() {
        try {
            return jdbcTemplate.query("SELECT * FROM REGISTRO_TIEMPO", new RegistroTiempoRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    public List<RegistroTiempo> getRegistrosPorInscripcion(int idInscripcion) {
        return jdbcTemplate.query(
                "SELECT * FROM REGISTRO_TIEMPO WHERE id_inscripcion=?",
                new RegistroTiempoRowMapper(),
                idInscripcion
        );
    }

}

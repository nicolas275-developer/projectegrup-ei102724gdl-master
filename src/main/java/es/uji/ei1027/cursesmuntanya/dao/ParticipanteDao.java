package es.uji.ei1027.cursesmuntanya.dao;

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
public class ParticipanteDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addParticipante(Participante participante) {
        jdbcTemplate.update("INSERT INTO PARTICIPANTE (num_federado, nombre, email, telefono, CP, provincia, nacionalidad, edad, genero) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                participante.getNumFederado(), participante.getNombre(), participante.getEmail(),
                participante.getTelefono(), participante.getCodigoPostal(),
                participante.getProvincia(), participante.getNacionalidad(),
                participante.getEdad(), participante.getGenero());
    }

    public Participante getParticipante(String numFederado) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM PARTICIPANTE WHERE num_federado = ?",
                    new ParticipanteRowMapper(), numFederado);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Participante> getParticipantes() {
        try {
            return jdbcTemplate.query("SELECT * FROM PARTICIPANTE", new ParticipanteRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    public List<Map<String, Object>> getParticipantesCarrera(int idCarrera){
        String sql = "SELECT p.nombre, p.num_federado, i.id_Inscripcion FROM participante p JOIN INSCRIPCION i ON p.num_federado = i.num_federado " +
                "JOIN carrera c ON i.id_carrera = c.id_carrera WHERE c.id_carrera = ?";
        return jdbcTemplate.query(sql, new Object[]{idCarrera}, (rs, rowNum) -> {
            Map<String, Object> m = new HashMap<>();
            m.put("numFederado", rs.getString("num_federado"));
            m.put("nombre", rs.getString("nombre"));
            m.put("idInscripcion", rs.getInt("id_inscripcion"));
            return m;
        });
    }
}
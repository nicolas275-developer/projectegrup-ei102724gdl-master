package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Genero;
import es.uji.ei1027.cursesmuntanya.model.Participante;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ParticipanteRowMapper implements RowMapper<Participante> {
    @Override
    public Participante mapRow(ResultSet rs, int rowNum) throws SQLException {
        Participante participante = new Participante();
        participante.setNumFederado(rs.getString("num_federado"));
        participante.setNombre(rs.getString("nombre"));
        participante.setEmail(rs.getString("email"));
        participante.setTelefono(rs.getString("telefono"));
        participante.setCodigoPostal(rs.getString("CP"));
        participante.setProvincia(rs.getString("provincia"));
        participante.setNacionalidad(rs.getString("nacionalidad"));
        participante.setEdad(rs.getInt("edad"));
        participante.setGenero(Genero.valueOf(rs.getString("genero")));
        return participante;
    }
}
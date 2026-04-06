package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Competicion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class CompeticionRowMapper implements RowMapper<Competicion> {
    @Override
    public Competicion mapRow(ResultSet rs, int rowNum) throws SQLException {
        Competicion competicion = new Competicion();
        competicion.setIdCompeticion(rs.getInt("id_competicion"));
        competicion.setCodigoPromotor(rs.getString("codigo_promotor"));
        competicion.setNombre(rs.getString("nombre"));
        competicion.setPuntoInicio(rs.getString("punto_inicio"));
        competicion.setPuntoFin(rs.getString("punto_fin"));
        competicion.setFechaCelebracion(rs.getObject("fecha_celebracion", LocalDate.class));
        competicion.setFechaInicioInscripciones(rs.getObject("fecha_inicio_inscripciones", LocalDate.class));
        competicion.setFechaFinInscripciones(rs.getObject("fecha_fin_inscripciones", LocalDate.class));
        competicion.setFechaRecogidaDorsal(rs.getDate("fecha_recogida_dorsal").toLocalDate());
        competicion.setHoraRecogidaDorsal(rs.getTime("hora_recogida_dorsal").toLocalTime());
        return competicion;
    }
}

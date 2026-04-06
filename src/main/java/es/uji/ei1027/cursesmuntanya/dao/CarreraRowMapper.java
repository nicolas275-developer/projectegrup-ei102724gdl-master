package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Carrera;
import es.uji.ei1027.cursesmuntanya.model.Complejidad;
import es.uji.ei1027.cursesmuntanya.model.Genero;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CarreraRowMapper implements RowMapper<Carrera> {
    @Override
    public Carrera mapRow(ResultSet rs, int rowNum) throws SQLException {
        Carrera carrera = new Carrera();
        carrera.setIdCarrera(rs.getInt("id_carrera"));
        carrera.setIdCompeticion(rs.getInt("id_competicion"));
        carrera.setDistancia(rs.getDouble("distancia"));
        carrera.setRuta(rs.getString("ruta"));
        carrera.setElevacion(rs.getInt("elevacion"));
        carrera.setEdadMinima(rs.getInt("edad_minima"));
        carrera.setComplejidad(Complejidad.valueOf(rs.getString("complejidad")));
        carrera.setGenero(Genero.valueOf(rs.getString("genero")));
        return carrera;
    }
}

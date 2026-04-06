package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.Empresa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmpresaDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addEmpresa(Empresa empresa) {
        jdbcTemplate.update("INSERT INTO PROMOTOR(nombre) VALUES(?)", empresa.getCodigo());
        jdbcTemplate.update("INSERT INTO EMPRESA (codigo, nombre_empresa, direccion, telefono) VALUES(?, ?, ?, ?)",
                empresa.getCodigo(), empresa.getNombreEmpresa(), empresa.getDireccion(), empresa.getTelefono());
    }

    public void deleteEmpresa(String codigo) {
        jdbcTemplate.update("DELETE FROM EMPRESA WHERE codigo=?", codigo);
    }

    public void updateEmpresa(Empresa empresa) {
        jdbcTemplate.update("UPDATE EMPRESA SET nombre_empresa=?, direccion=?, telefono=? WHERE codigo=?",
                empresa.getNombreEmpresa(), empresa.getDireccion(), empresa.getTelefono(), empresa.getCodigo());
    }

    public Empresa getEmpresa(String codigo) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM EMPRESA WHERE codigo = ?",
                    new EmpresaRowMapper(), codigo);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Empresa> getEmpresas() {
        try {
            return jdbcTemplate.query("SELECT * FROM EMPRESA", new EmpresaRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}

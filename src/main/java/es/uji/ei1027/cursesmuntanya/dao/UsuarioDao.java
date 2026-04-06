package es.uji.ei1027.cursesmuntanya.dao;

import es.uji.ei1027.cursesmuntanya.model.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Collection;

@Repository
public class UsuarioDao implements UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static class UserRowMapper implements org.springframework.jdbc.core.RowMapper<UserDetails> {
        public UserDetails mapRow(ResultSet rs, int rowNum) throws SQLException {
            UserDetails user = new UserDetails();
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            user.setRol(rs.getString("rol"));
            user.setNumFederado(rs.getString("num_federat"));
            user.setNombre(rs.getString("nom"));
            return user;
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username, String password) {
        List<UserDetails> users = jdbcTemplate.query(
                "SELECT * FROM usuari WHERE username = ?",
                new UserRowMapper(),
                username);

        if (users.isEmpty())
            return null;

        UserDetails user = users.get(0);

        if (user.getPassword().equals(password)) {
            return user;
        } else {
            return null;
        }
    }

    @Override
    public Collection<UserDetails> listAllUsers() {
        return jdbcTemplate.query("SELECT * FROM usuari", new UserRowMapper());
    }
}

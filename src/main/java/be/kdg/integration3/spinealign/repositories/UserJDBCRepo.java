package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Security;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

import static be.kdg.integration3.spinealign.model.dataprocessing.Security.checkPassword;

@Repository
public class UserJDBCRepo implements UserRepo {

    private JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert userInsert;

    @Autowired
    public UserJDBCRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.userInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("users")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public void createUserTable() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS users (" +
                "id SERIAL PRIMARY KEY, " +
                "name VARCHAR(20), " +
                "password VARCHAR(200), " +
                "role VARCHAR(20))");
    }

    @Override
    public void createAccount(String username, String password) {
        if (userExists(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        String hashedPassword;
        try {
            hashedPassword = Security.hashPassword(password);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("name", username);
        parameters.put("password", hashedPassword);
        parameters.put("role", username.equals("elle") || username.equals("nathan") ? "admin" : "user");

        Number generatedId = userInsert.executeAndReturnKey(parameters);
    }

    private boolean userExists(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE LOWER(name) = LOWER(?)";
        return jdbcTemplate.queryForObject(sql, Integer.class, username) > 0;
    }

    @Override
    public void login(String username, String password) {
        if (!userExists(username)) {
            throw new IllegalArgumentException("Username does not exist");
        }

        String hashedPassword = jdbcTemplate.queryForObject(
                "SELECT password FROM users WHERE LOWER(name) = LOWER(?)", String.class, username);

        try {
            if (!checkPassword(password, hashedPassword)) {
                throw new IllegalArgumentException("Incorrect password");
            }
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public void showUserCredentials(String username) {
        String sql = "SELECT name, password, role FROM users WHERE LOWER(name) = LOWER(?)";
        jdbcTemplate.query(sql, (resultSet, rowNum) -> {
            String retrievedUsername = resultSet.getString("name");
            String retrievedPassword = resultSet.getString("password");
            String retrievedRole = resultSet.getString("role");

            System.out.println("Username: " + retrievedUsername);
            System.out.println("Password: " + retrievedPassword);
            System.out.println("Role: " + retrievedRole);
            return null;
        }, username);
    }

    public void showUserRole(String username) {
        String sql = "SELECT role FROM users WHERE LOWER(name) = LOWER(?)";
        String retrievedRole = jdbcTemplate.queryForObject(sql, String.class, username);

        System.out.println("Role: " + retrievedRole);
    }

}

package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.usermanagement.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Repository
public class UserJDBCRepo implements UserRepo {

    final Logger logger = LoggerFactory.getLogger(UserJDBCRepo.class);

    private JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert userInsert;

    public UserJDBCRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.userInsert = new SimpleJdbcInsert(jdbcTemplate).withTableName("USERS")
                .usingGeneratedKeyColumns("ID");
    }

    @Override
    public void createUserTable() {
        logger.info("Creating users table!");
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS USERS (" +
                "ID INTEGER auto_increment," +
                "NAME CHARACTER VARYING(20) not null," +
                "PASSWORD CHARACTER VARYING(20))");
    }

    @Override
    public User createAccount(User user) {
        try{
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("NAME", user.getUsername());
            parameters.put("PASSWORD", user.getPassword());

            int userID = userInsert.executeAndReturnKey(parameters).intValue();
            user.setUserID(userID);
            return user;
        }catch (Exception e){
            logger.error("Error creating account", e);
            return null;
        }

//        try (Connection connection = DriverManager.getConnection(url)) {
//            String sql = "INSERT INTO users (name, password) VALUES (?, ?)";
//            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
//                preparedStatement.setString(1, username);
//                preparedStatement.setString(2, password);
//                preparedStatement.executeUpdate();
//            }
//        } catch (SQLException e) {
//            logger.error("Error creating account", e);
//        }
    }

    @Override
    public void updateAccount(String username, String password) {
        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "UPDATE users SET password = ? WHERE name = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, password);
                preparedStatement.setString(2, username);
                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            logger.error("Error updating account", e);
        }
    }

}
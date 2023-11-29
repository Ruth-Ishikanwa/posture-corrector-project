package be.kdg.integration3.spinealign.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Component
public class UserJDBCRepo implements UserRepo {

    final Logger logger = LoggerFactory.getLogger(UserJDBCRepo.class);

    String url;

    public UserJDBCRepo(@Value("jdbc:h2:file:./db/spinealigndb") String url) {
        this.url = url;
    }

    @Override
    public void createUserTable() {
        try (Connection connection = DriverManager.getConnection(url)) {
            connection.prepareStatement("CREATE TABLE IF NOT EXISTS users (" +
                    "id SERIAL PRIMARY KEY, " +
                    "name VARCHAR(20), " +
                    "password VARCHAR(20))"
            ).executeUpdate();


        } catch (Exception e) {
            logger.error("Error creating user table", e);
        }

    }

    @Override
    public void createAccount(String username, String password) {
        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "INSERT INTO users (name, password) VALUES (?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, password);
                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            logger.error("Error creating account", e);
        }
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
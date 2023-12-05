package be.kdg.integration3.spinealign.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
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
        if (userExists(username)) {
            logger.error("Username already exists");
            throw new IllegalArgumentException("Username already exists");
        }

        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "INSERT INTO users (name, password) VALUES (LOWER(?), ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, password);
                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            logger.error("Error creating account", e);
        }
    }

    private boolean userExists(String username) {
        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "SELECT COUNT(*) FROM users WHERE LOWER(name) = LOWER(?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        int count = resultSet.getInt(1);
                        return count > 0;
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("Error checking if user exists", e);
        }
        return false;
    }

    @Override
    public void login(String username, String password) {
        if (!userExists(username)) {
            logger.error("Username does not exist");
            throw new IllegalArgumentException("Username does not exist");
        }

        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "SELECT COUNT(*) FROM users WHERE LOWER(name) = LOWER(?) AND password = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, password);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        int count = resultSet.getInt(1);
                        if (count == 0) {
                            logger.error("Password incorrect");
                            throw new IllegalArgumentException("Password incorrect");
                        }
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("Error logging in", e);
        }
    }

}
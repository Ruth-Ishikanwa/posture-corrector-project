package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Security;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.security.NoSuchAlgorithmException;
import java.sql.*;

import static be.kdg.integration3.spinealign.model.dataprocessing.Security.checkPassword;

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
                    "password VARCHAR(200), " +
                    "role VARCHAR(20))"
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
            String sql = "INSERT INTO users (name, password, role) VALUES (LOWER(?), ?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);
                // preparedStatement.setString(2, password);

                // Hash the password
                String hashedPassword = Security.hashPassword(password);
                preparedStatement.setString(2, hashedPassword);

                if (username.equals("elle" ) || username.equals("nathan")) {
                    preparedStatement.setString(3, "admin");
                } else {
                    preparedStatement.setString(3, "user");
                }

                preparedStatement.executeUpdate();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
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
            String sql = "SELECT password FROM users WHERE LOWER(name) = LOWER(?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        String hashedPassword = resultSet.getString("password");
                        if (!checkPassword(password, hashedPassword)) {

                            // Sout for DBConfig, can be commented out later
                            System.out.println("Incorrect password!");

                            logger.error("Password incorrect");
                            throw new IllegalArgumentException("Password incorrect");
                        }

                        // Sout for DBConfig, can be commented out later
                        System.out.println("Password correct!");
                    }
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (SQLException e) {
            logger.error("Error logging in", e);
        }
    }

    public void showUserCredentials(String username) {
        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "SELECT name, password, role FROM users WHERE LOWER(name) = LOWER(?)";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        // Retrieve user credentials from the result set
                        String retrievedUsername = resultSet.getString("name");
                        String retrievedPassword = resultSet.getString("password");
                        String retrievedRole = resultSet.getString("role");

                        // Do something with the retrieved credentials
                        System.out.println("Username: " + retrievedUsername);
                        System.out.println("Password: " + retrievedPassword);
                        System.out.println("Role: " + retrievedRole);
                    } else {
                        System.out.println("User not found");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // NATHAN'S LOGIN METHOD
   /* @Override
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
    } */

    public void showUserRole(String username){
        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "SELECT role FROM users WHERE LOWER(name) = LOWER(?)";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {

                        String retrievedRole = resultSet.getString("role");
                        System.out.println("Role: " + retrievedRole);

                    } else {
                        System.out.println("User not found");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
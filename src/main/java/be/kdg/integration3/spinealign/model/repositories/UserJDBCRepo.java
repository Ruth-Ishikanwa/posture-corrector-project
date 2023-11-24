package be.kdg.integration3.spinealign.model.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;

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
}

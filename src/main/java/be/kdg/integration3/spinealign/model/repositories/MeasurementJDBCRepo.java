package be.kdg.integration3.spinealign.model.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;

@Component
public class MeasurementJDBCRepo implements MeasurementRepo {

    final Logger logger = LoggerFactory.getLogger(MeasurementJDBCRepo.class);

    String url;

    public MeasurementJDBCRepo(@Value("jdbc:h2:file:./db/spinealigndb") String url) {
        this.url = url;
    }


    @Override
    public void createMsmtTable() {
        try (Connection connection = DriverManager.getConnection(url)) {
            connection.prepareStatement("CREATE TABLE IF NOT EXISTS measurements (" +
                    "id SERIAL PRIMARY KEY, " +
                    "userId INT, " +
                    "flexValue INT NOT NULL, " +
                    "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (userId) REFERENCES users(id))"
            ).executeUpdate();


        } catch (Exception e) {
            logger.error("Error creating msmt table", e);
        }
    }
}

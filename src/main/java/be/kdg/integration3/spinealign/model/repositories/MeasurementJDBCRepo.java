package be.kdg.integration3.spinealign.model.repositories;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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

    @Override
    public void insertMeasurements(int data) {
        try (Connection connection = DriverManager.getConnection(url)) {
            String sql = "INSERT INTO IntegerTable (Column1) VALUES (?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setInt(1, data);
                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Integer> getLastFiveData() {
        List<Integer> measurements = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./db/spinealigndb")) {
            String sql = "SELECT Column1 FROM IntegerTable ORDER BY Column1 DESC LIMIT 5";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    while (resultSet.next()) {
                        int data = resultSet.getInt("Column1");
                        measurements.add(data);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return measurements;
    }
}

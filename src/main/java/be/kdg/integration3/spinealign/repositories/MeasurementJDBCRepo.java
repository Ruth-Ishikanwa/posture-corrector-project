package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

@Repository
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
            // Get the current timestamp
            LocalDateTime currentDateTime = LocalDateTime.now();

            // SQL query with two columns: TimeStamp and measurement_value
            String sql = "INSERT INTO measurements (timestamp, flexvalue, userid) VALUES (?, ?, 1)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                // Set values for both columns
                preparedStatement.setTimestamp(1, Timestamp.valueOf(currentDateTime));
                preparedStatement.setInt(2, data);

                // Execute the update
                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Measurement> getData(String username, Date date) {
        List<Measurement> measurements = new ArrayList<>();
        int month = date.getMonth() + 1;
        int day = date.getDate();
        logger.info("Month: {}", month);
        logger.info("Day: {}", day);

        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./db/spinealigndb")) {
            String sql = "SELECT m.timestamp, m.flexvalue FROM measurements m JOIN users u ON m.userid = u.id " +
                    "WHERE LOWER(u.name) = LOWER(?) AND " +
                    "MONTH(m.timestamp) = ? AND DAY(m.timestamp) = ? " +
                    "ORDER BY m.timestamp DESC LIMIT 50";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);
                preparedStatement.setObject(2, month);
                preparedStatement.setObject(3, day);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    while (resultSet.next()) {
                        Measurement data = new Measurement(
                                resultSet.getInt("flexvalue"),
                                resultSet.getTimestamp("timestamp").toLocalDateTime()
                        );
                        measurements.add(data);
                    }
                }

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return measurements;
    }


    @Override
    public List<Measurement> getYesterdayData(String username) {
        List<Measurement> measurements = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./db/spinealigndb")) {
            String sql = "SELECT m.timestamp, m.flexvalue FROM measurements m join users u on m.userid = u.id WHERE LOWER(u.name) = LOWER(?) AND m.timestamp > CURRENT_TIMESTAMP - INTERVAL '1' DAY ORDER BY timeStamp DESC LIMIT 50";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, username);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    // Check if the result set is not empty
                    if (resultSet.next()) {
                        do {
                            // Assuming Measurement class has an appropriate constructor
                            Measurement data = new Measurement(
                                    resultSet.getInt("flexvalue"),
                                    resultSet.getTimestamp("timestamp").toLocalDateTime()
                            );
                            measurements.add(data);
                        } while (resultSet.next());
                    } else {
                        System.out.println("No data found for user: " + username);
                        return null;
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return measurements;
    }


    public int getLatestValue() {
        int latestValue = 0;

        try (Connection connection = DriverManager.getConnection("jdbc:h2:file:./db/spinealigndb")) {
            String sql = "SELECT measurement_value FROM temp ORDER BY TimeStamp DESC LIMIT 1";
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    while (resultSet.next()) {
                        latestValue = resultSet.getInt("measurement_value");
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return latestValue;
    }
}

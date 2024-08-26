package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Repository
public class MeasurementJDBCRepo implements MeasurementRepo {

    private final Logger logger = LoggerFactory.getLogger(MeasurementJDBCRepo.class);
    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert measurementInsert;

    @Autowired
    public MeasurementJDBCRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.measurementInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("measurements")
                .usingGeneratedKeyColumns("id");
    }

    @Override
    public void createMsmtTable() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS measurements (" +
                "id SERIAL PRIMARY KEY, " +
                "userId INT, " +
                "flexValue INT NOT NULL, " +
                "timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (userId) REFERENCES users(id))");
    }

    @Override
    public void insertMeasurements(int data) {
        LocalDateTime currentDateTime = LocalDateTime.now();

        Map<String, Object> parameters = Map.of(
                "timestamp", Timestamp.valueOf(currentDateTime),
                "flexValue", data,
                "userId", 1 // assuming a default user ID for simplicity
        );

        try {
            Number generatedId = measurementInsert.executeAndReturnKey(parameters);
            logger.info("Data inserted successfully with ID: {}", generatedId);
        } catch (Exception e) {
            logger.error("Error inserting data: {}", e.getMessage());
        }
    }

    @Override
    public List<Measurement> getData(String username, Date date) {
        // Use to_char to extract month and day to avoid compatibility issues
        String sql = "SELECT m.timestamp, m.flexvalue " +
                "FROM measurements m " +
                "JOIN users u ON m.userid = u.id " +
                "WHERE LOWER(u.name) = LOWER(?) " +
                "AND to_char(m.timestamp, 'MM') = to_char(?, 'MM') " +
                "AND to_char(m.timestamp, 'DD') = to_char(?, 'DD') " +
                "ORDER BY m.timestamp DESC LIMIT 50";

        return jdbcTemplate.query(sql, (resultSet, rowNum) ->
                        new Measurement(resultSet.getInt("flexvalue"),
                                resultSet.getTimestamp("timestamp").toLocalDateTime()),
                username, new java.sql.Date(date.getTime()), new java.sql.Date(date.getTime()));
    }

    @Override
    public List<Measurement> getYesterdayData(String username) {
        String sql = "SELECT m.timestamp, m.flexvalue FROM measurements m " +
                "JOIN users u ON m.userid = u.id " +
                "WHERE LOWER(u.name) = LOWER(?) " +
                "AND m.timestamp::date = (CURRENT_DATE - INTERVAL '1 DAY') " +
                "ORDER BY m.timestamp DESC LIMIT 50";

        return jdbcTemplate.query(sql, (resultSet, rowNum) ->
                        new Measurement(
                                resultSet.getInt("flexvalue"),
                                resultSet.getTimestamp("timestamp").toLocalDateTime()),
                username);
    }
}

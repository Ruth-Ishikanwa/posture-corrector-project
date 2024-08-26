package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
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

        measurementInsert.executeAndReturnKey(parameters);
    }

    @Override
    public List<Measurement> findAll() {
        String sql = "SELECT m.timestamp, m.flexvalue FROM measurements m ORDER BY m.timestamp DESC";
        return jdbcTemplate.query(sql, (resultSet, rowNum) ->
                new Measurement(
                        resultSet.getInt("flexvalue"),
                        resultSet.getTimestamp("timestamp").toLocalDateTime()));
    }

    @Override
    public List<Measurement> getData(String username, Date date) {
        int month = date.getMonth() + 1;
        int day = date.getDate();

        String sql = "SELECT m.timestamp, m.flexvalue " +
                "FROM measurements m " +
                "JOIN users u ON m.userid = u.id " +
                "WHERE LOWER(u.name) = LOWER(?) " +
                "AND EXTRACT(MONTH FROM m.timestamp) = ? " +
                "AND EXTRACT(DAY FROM m.timestamp) = ? " +
                "ORDER BY m.timestamp DESC LIMIT 50";

        return jdbcTemplate.query(sql, (resultSet, rowNum) ->
                        new Measurement(resultSet.getInt("flexvalue"),
                                resultSet.getTimestamp("timestamp").toLocalDateTime()),
                username, month, day);
    }

    @Override
    public List<Measurement> getYesterdayData(String username) {
        String sql = "SELECT m.timestamp, m.flexvalue FROM measurements m " +
                "JOIN users u ON m.userid = u.id " +
                "WHERE LOWER(u.name) = LOWER(?) " +
                "AND DATE_TRUNC('day', m.timestamp) = CURRENT_DATE - INTERVAL '1' DAY " +
                "ORDER BY timestamp DESC LIMIT 50";

        return jdbcTemplate.query(sql, (resultSet, rowNum) ->
                        new Measurement(
                                resultSet.getInt("flexvalue"),
                                resultSet.getTimestamp("timestamp").toLocalDateTime()),
                username);
    }

    // New method to fetch real-time data from the last hour
    @Override
    public List<Measurement> getRealTimeData() {
        String sql = "SELECT * FROM measurements WHERE timestamp >= NOW() - INTERVAL '1 hour' ORDER BY timestamp DESC";
        return jdbcTemplate.query(sql, (resultSet, rowNum) ->
                new Measurement(resultSet.getInt("flexvalue"),
                        resultSet.getTimestamp("timestamp").toLocalDateTime()));
    }

    // New method to fetch historical data for the last 'n' days
    @Override
    public List<Measurement> getHistoricalData(int daysBack) {
        String sql = "SELECT * FROM measurements WHERE timestamp >= NOW() - INTERVAL '" + daysBack + " days' ORDER BY timestamp DESC";
        return jdbcTemplate.query(sql, (resultSet, rowNum) ->
                new Measurement(resultSet.getInt("flexvalue"),
                        resultSet.getTimestamp("timestamp").toLocalDateTime()));
    }

}
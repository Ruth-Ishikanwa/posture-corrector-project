package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.usermanagement.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Repository
public class NotificationTemplateRepo implements NotificationsRepo {
    private Logger logger = LoggerFactory.getLogger(NotificationTemplateRepo.class);
    private JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert notificationInsert;

    public NotificationTemplateRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.notificationInsert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("NOTIFICATIONS")
                .usingGeneratedKeyColumns("ID");
    }

    private static Notification mapNotificationsRow(ResultSet rs, int i) throws SQLException {
        return new Notification(
                rs.getString("MESSAGE"));
    }

    @Override
    public void createNotificationsTable() {
        logger.info("Creating notifications table!");
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS NOTIFICATIONS (" +
                "ID INTEGER auto_increment," +
                "MESSAGE CHARACTER VARYING(100) not null," +
                "CONSTRAINT NOTIFICATIONS_pk PRIMARY KEY (ID)," +
                ")");
    }

    @Override
    public Notification createNotifications(Notification notification) {
        logger.info("Creating the notifications and inserting them into the db!");
        Map<String, Object> parameters = Map.of(
                "MESSAGE", notification.getMessage()
        );
        notificationInsert.execute(parameters);
        return notification;
    }

    @Override
    public List<Notification> showAllNotifications() {
        logger.info("Showing all notifications!");
        return jdbcTemplate.query("SELECT MESSAGE FROM NOTIFICATIONS",
                (rs, rowNum) -> {
                    Notification notification = new Notification();
                    notification.setMessage(rs.getString("MESSAGE"));

                    // Determine category based on the message (example logic)
                    if (notification.getMessage().contains("very bad")) {
                        notification.setCategory(Notification.Categories.VERY_BAD);
                    } else if (notification.getMessage().contains("bad")) {
                        notification.setCategory(Notification.Categories.BAD);
                    } else if (notification.getMessage().contains("ok")) {
                        notification.setCategory(Notification.Categories.OK);
                    } else if (notification.getMessage().contains("good")) {
                        notification.setCategory(Notification.Categories.GOOD);
                    } else if (notification.getMessage().contains("very good")) {
                        notification.setCategory(Notification.Categories.VERY_GOOD);
                    } else {
                        notification.setCategory(Notification.Categories.UNKNOWN);
                    }
                    return notification;
                });
    }
}

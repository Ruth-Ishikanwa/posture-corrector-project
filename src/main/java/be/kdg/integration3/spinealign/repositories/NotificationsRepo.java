package be.kdg.integration3.spinealign.repositories;
import be.kdg.integration3.spinealign.model.usermanagement.Notification;

import java.util.List;

public interface NotificationsRepo {
    void createNotificationsTable();
    Notification createNotifications(Notification notification);
    List<Notification> showAllNotifications();
    }

package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.usermanagement.Notification;

import java.util.List;

public interface NotificationsService {
void addNotificationTable();
    Notification addNotifications(Notification notification);
    List<Notification> displayAllNotifications();
}

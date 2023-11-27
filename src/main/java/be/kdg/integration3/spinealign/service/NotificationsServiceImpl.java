package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.usermanagement.Notification;
import be.kdg.integration3.spinealign.repositories.NotificationsRepo;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class NotificationsServiceImpl implements NotificationsService {
    private NotificationsRepo notificationsRepo;

    public NotificationsServiceImpl(NotificationsRepo notificationsRepo) {
        this.notificationsRepo = notificationsRepo;
    }

    @Override
    public void addNotificationTable() {
        notificationsRepo.createNotificationsTable();
    }

    @Override
    public Notification addNotifications(Notification notification) {
        return notificationsRepo.createNotifications(notification);
    }

    @Override
    public List<Notification> displayAllNotifications() {
        return notificationsRepo.showAllNotifications();
    }
}

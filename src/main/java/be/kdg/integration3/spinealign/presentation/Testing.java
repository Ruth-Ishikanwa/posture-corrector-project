package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.service.NotificationsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Testing implements CommandLineRunner {
    private Logger logger = LoggerFactory.getLogger(Testing.class);

    Scanner scanner = new Scanner(System.in);

    private NotificationsService notificationsService;

    @Autowired
    public Testing(NotificationsService notificationsService) {
        this.notificationsService = notificationsService;
    }

    public void show() {
        System.out.println("What do you want to do?");
        System.out.println("1) show all notifications");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> showingAllNotifications();
        }
    }

    private void showingAllNotifications() {
        logger.info("showing all notifications");
        try {
            notificationsService.displayAllNotifications().forEach(System.out::println);
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    @Override
    public void run(String... args) throws Exception {
        show();
    }
}

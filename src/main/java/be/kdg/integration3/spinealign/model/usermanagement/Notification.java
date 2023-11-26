package be.kdg.integration3.spinealign.model.usermanagement;

import be.kdg.integration3.spinealign.model.dataprocessing.Categories;
import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.model.repositories.MeasurementRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Notification {
    private ScheduledExecutorService scheduler;

    private int lastIntValue = Integer.MIN_VALUE;  // Initial value to ensure the first value triggers the alert
    private LocalDateTime lastIntAboveThresholdTime = LocalDateTime.now();

    // Replace this with your actual storage mechanism for integer values
    // For example, you might have a list or a database to store the values.
    private MeasurementRepo measurementRepo;

    public Notification(MeasurementRepo measurementRepo) {
        this.measurementRepo = measurementRepo;
    }

    public void startScheduler() {
        scheduler = Executors.newScheduledThreadPool(1);

        // Schedule a task to run every minute
        scheduler.scheduleAtFixedRate(this::checkIntValues, 0, 1, TimeUnit.MINUTES);
    }

    public void stopScheduler() {
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdown();
        }
    }

    private void checkIntValues() {
        // Get the latest int value from your storage
        int latestIntValue = measurementRepo.getLatestValue();

        if (latestIntValue >= 700) {
            lastIntAboveThresholdTime = LocalDateTime.now();
            lastIntValue = latestIntValue;
        } else {
            LocalDateTime currentTime = LocalDateTime.now();
            Duration durationSinceLastThreshold = Duration.between(lastIntAboveThresholdTime, currentTime);

            // Check if no value has passed 700 for the last 5 minutes
            if (durationSinceLastThreshold.toMinutes() >= 5) {
                sendAlert();
            }
        }
    }

    private void sendAlert() {
        // Implement your logic to send an alert here
        // This method will be called when no value has passed 700 for 5 minutes
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Sending alert at: " + now);

        // Use RestTemplate to make a request to the server
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://localhost:1111/usercenter/sendAlert"; // Update the URL with your server details
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

        // Print the response (for debugging purposes)
        System.out.println("Response from server: " + response.getBody());
    }
}
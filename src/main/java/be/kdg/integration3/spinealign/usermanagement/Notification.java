package be.kdg.integration3.spinealign.usermanagement;

import be.kdg.integration3.spinealign.dataprocessing.Categories;
import be.kdg.integration3.spinealign.dataprocessing.PostureData;
import be.kdg.integration3.spinealign.webdevelopment.Website;

import java.time.LocalDate;

public class Notification {
    private int notificationID;
    private String message;
    private LocalDate timeStamp;

    public String notifyUser(Notification notification) {
        PostureData postureData = new PostureData();
        postureData.categorizeData();

        if (notification.equals(Categories.VERY_BAD)) {
            message = "Your posture is very bad, please don't forget to correct it...";
        } else if (notification.equals(Categories.BAD)) {
            message = "Your posture is bad, please correct it...";
        } else if (notification.equals(Categories.OK)) {
            message = "Your posture is ok, but could be better.";
        } else if (notification.equals(Categories.GOOD)) {
            message = "Your posture is good, keep it up!";
        } else if (notification.equals(Categories.VERY_GOOD)) {
            message = "Your posture is very good, keep it up!";
        }
        return message;
    }

}

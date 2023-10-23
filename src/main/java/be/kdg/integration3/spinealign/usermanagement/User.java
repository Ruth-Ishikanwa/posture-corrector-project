package be.kdg.integration3.spinealign.usermanagement;

import be.kdg.integration3.spinealign.devicemanagement.Device;

public class User {
    private int userID;
    private String username;
    private String password;
    private Notification notification;
    private Device device;
    private Rating rating;

    public boolean logIn(String username, String password) {
        return false;
    }

    public Rating provideRating() {

    }
}

package be.kdg.integration3.spinealign.model.usermanagement;

import be.kdg.integration3.spinealign.model.devicemanagement.Device;

public class User {
    private int userID;
    private String username;
    private String password;
    private Notification notification;
    private Device device;
    private Rating rating;

    public User(int userID, String username, String password, Notification notification, Device device, Rating rating) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.notification = notification;
        this.device = device;
        this.rating = rating;
    }

    public User(int userID, String username, String password) {
        this.userID = userID;
        this.username = username;
        this.password = password;
    }

    public boolean logIn(String username, String password) {
        return false;
    }
    public Rating provideRating() {
        switch (rating) {
            case ONE_STAR:
                return Rating.ONE_STAR;
            case TWO_STARS:
                return Rating.TWO_STARS;
            case THREE_STARS:
                return Rating.THREE_STARS;
            case FOUR_STARS:
                return Rating.FOUR_STARS;
            case FIVE_STARS:
                return Rating.FIVE_STARS;
            default:
                return Rating.NORATING;
        }
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Notification getNotification() {
        return notification;
    }

    public void setNotification(Notification notification) {
        this.notification = notification;
    }

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    public Rating getRating() {
        return rating;
    }

    public void setRating(Rating rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "User{" +
                "userID=" + userID +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", notification=" + notification +
                ", device=" + device +
                ", rating=" + rating +
                ", provideRating=" + provideRating() +
                '}';
    }
}

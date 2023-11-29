package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.model.devicemanagement.Device;
import be.kdg.integration3.spinealign.model.usermanagement.Rating;

public class UserViewModel {
    private int userID;
    private String username;
    private String password;
    private Device device;
    private Rating rating;
    public UserViewModel(){}

    public UserViewModel(int userID, String username, String password, Device device, Rating rating) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.device = device;
        this.rating = rating;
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
        return "UserViewModel{" +
                "userID=" + userID +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", device=" + device +
                ", rating=" + rating +
                '}';
    }
}

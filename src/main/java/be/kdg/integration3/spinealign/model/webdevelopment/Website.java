package be.kdg.integration3.spinealign.model.webdevelopment;

import be.kdg.integration3.spinealign.model.dataprocessing.Graph;
import be.kdg.integration3.spinealign.model.dataprocessing.PostureData;
import be.kdg.integration3.spinealign.model.usermanagement.Notification;

public class Website {
    private int websiteID;
    private String url;
    private Notification notification;
    private PostureData postureData;

    public Website(int websiteID, String url, Notification notification, PostureData postureData) {
        this.websiteID = websiteID;
        this.url = url;
        this.notification = notification;
        this.postureData = postureData;
    }

    public Graph displayGraph() {
        return null;
    }

    //return message of notification from Notification class
    public boolean sendNotification() {
        Notification notification = new Notification();
        String message = notification.notifyUser(notification);
        System.out.println(message);
        return false;
    }

    public int getWebsiteID() {
        return websiteID;
    }

    public void setWebsiteID(int websiteID) {
        this.websiteID = websiteID;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Notification getNotification() {
        return notification;
    }

    public void setNotification(Notification notification) {
        this.notification = notification;
    }

    public PostureData getPostureData() {
        return postureData;
    }

    public void setPostureData(PostureData postureData) {
        this.postureData = postureData;
    }

    @Override
    public String toString() {
        return "Website{" +
                "websiteID=" + websiteID +
                ", url='" + url + '\'' +
                ", notification=" + notification +
                ", postureData=" + postureData +
                ", displayGraph=" + displayGraph() +
                '}';
    }
}

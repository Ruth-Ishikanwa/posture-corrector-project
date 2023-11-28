package be.kdg.integration3.spinealign.model.webdevelopment;

import be.kdg.integration3.spinealign.model.dataprocessing.Graph;
import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

public class Website {
    private int websiteID;
    private String url;
    private Measurement postureData;

    public Website(int websiteID, String url, Measurement postureData) {
        this.websiteID = websiteID;
        this.url = url;
        this.postureData = postureData;
    }

    public Graph displayGraph() {
        return null;
    }

    //return message of notification from Notification class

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

    public Measurement getPostureData() {
        return postureData;
    }

    public void setPostureData(Measurement postureData) {
        this.postureData = postureData;
    }

    @Override
    public String toString() {
        return "Website{" +
                "websiteID=" + websiteID +
                ", url='" + url + '\'' +
                ", postureData=" + postureData +
                ", displayGraph=" + displayGraph() +
                '}';
    }
}

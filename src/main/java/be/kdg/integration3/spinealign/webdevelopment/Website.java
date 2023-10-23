package be.kdg.integration3.spinealign.webdevelopment;

import be.kdg.integration3.spinealign.dataprocessing.Graph;
import be.kdg.integration3.spinealign.dataprocessing.PostureData;
import be.kdg.integration3.spinealign.usermanagement.Notification;

public class Website {
    private int websiteID;
    private String url;
    private Notification notification;
    private PostureData postureData;

    public Graph displayGraph() {
        return null;
    }

    public boolean sendNotification(String notification) {
        return false;
    }
}

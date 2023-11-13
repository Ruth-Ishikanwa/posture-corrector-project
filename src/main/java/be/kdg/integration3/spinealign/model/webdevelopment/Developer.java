package be.kdg.integration3.spinealign.model.webdevelopment;

import be.kdg.integration3.spinealign.model.devicemanagement.Device;

public class Developer {
    private int developerID;
    private Website website;
    private Device device;

    public Developer(int developerID, Website website, Device device) {
        this.developerID = developerID;
        this.website = website;
        this.device = device;
    }

    //should be gone ig? unless someone knows how to?
    public Website createWebsite(){
return null;
    }

    public int getDeveloperID() {
        return developerID;
    }

    public void setDeveloperID(int developerID) {
        this.developerID = developerID;
    }

    public Website getWebsite() {
        return website;
    }

    public void setWebsite(Website website) {
        this.website = website;
    }

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    @Override
    public String toString() {
        return "Developer{" +
                "developerID=" + developerID +
                ", website=" + website +
                ", device=" + device +
                ", createWebsite=" + createWebsite() +
                '}';
    }
}

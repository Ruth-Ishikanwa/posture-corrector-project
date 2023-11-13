package be.kdg.integration3.spinealign.model.webdevelopment;

import be.kdg.integration3.spinealign.model.dataprocessing.PostureData;

public class Database {
    private int databaseID;
    private String url;
    private PostureData postureData;

    public Database(int databaseID, String url, PostureData postureData) {
        this.databaseID = databaseID;
        this.url = url;
        this.postureData = postureData;
    }

    public PostureData[] getPostureData() {
        return null;
    }

    public int getDatabaseID() {
        return databaseID;
    }

    public void setDatabaseID(int databaseID) {
        this.databaseID = databaseID;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setPostureData(PostureData postureData) {
        this.postureData = postureData;
    }

    @Override
    public String toString() {
        return "Database{" +
                "databaseID=" + databaseID +
                ", url='" + url + '\'' +
                ", postureData=" + postureData +
                '}';
    }
}

package be.kdg.integration3.spinealign.dataprocessing;

import java.time.LocalDate;

public class PostureData {
    private int postureData;
    private LocalDate timeStamp;
    private Categories categories;

    public PostureData(int postureData, LocalDate timeStamp, Categories categories) {
        this.postureData = postureData;
        this.timeStamp = timeStamp;
        this.categories = categories;
    }

    public void categorizeData(){

    }

    public int getPostureData() {
        return postureData;
    }

    public void setPostureData(int postureData) {
        this.postureData = postureData;
    }

    public LocalDate getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDate timeStamp) {
        this.timeStamp = timeStamp;
    }

    public Categories getCategories() {
        return categories;
    }

    public void setCategories(Categories categories) {
        this.categories = categories;
    }

    @Override
    public String toString() {
        return "PostureData{" +
                "postureData=" + postureData +
                ", timeStamp=" + timeStamp +
                ", categories=" + categories +
                '}';
    }
}

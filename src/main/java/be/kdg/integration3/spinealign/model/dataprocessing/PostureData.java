package be.kdg.integration3.spinealign.model.dataprocessing;

import java.time.LocalDate;

public class PostureData {
    private int postureData;
    private LocalDate timeStamp;
    private Categories categories;

    public PostureData() {
    }

    public PostureData(int postureData, LocalDate timeStamp, Categories categories) {
        this.postureData = postureData;
        this.timeStamp = timeStamp;
        this.categories = categories;
    }

    public void categorizeData() {
        if (postureData < 0) {
            categories = Categories.VERY_BAD;
        } else if (postureData > 0 && postureData < 50) {
            categories = Categories.BAD;
        } else if (postureData > 50 && postureData < 75) {
            categories = Categories.OK;
        } else if (postureData > 75 && postureData < 100) {
            categories = Categories.GOOD;
        } else if (postureData > 100) {
            categories = Categories.VERY_GOOD;
        }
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

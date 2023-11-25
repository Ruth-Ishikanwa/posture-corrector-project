package be.kdg.integration3.spinealign.model.dataprocessing;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Measurement {
    private int id;
    private int userId;
    private int postureData;
    private LocalDateTime timeStamp;
    private Categories categories;
    private List<Integer> measurements;

    public Measurement() {
    }

    public Measurement(int id, int userId, int postureData, LocalDateTime timeStamp, Categories categories) {
        this.id = id;
        this.userId = userId;
        this.postureData = postureData;
        this.timeStamp = timeStamp;
        this.categories = categories;
    }

    public Measurement(int postureData, LocalDateTime timeStamp) {
        this.postureData = postureData;
        this.timeStamp = timeStamp;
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

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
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

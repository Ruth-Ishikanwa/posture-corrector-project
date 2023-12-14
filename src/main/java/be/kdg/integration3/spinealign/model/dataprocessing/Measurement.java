package be.kdg.integration3.spinealign.model.dataprocessing;

import org.springframework.format.datetime.DateFormatter;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Measurement {
    private int id;
    private int userId;
    private int postureData;
    private LocalDateTime timeStamp;
    private Categories categories;
    private List<Integer> measurements;
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yy    HH:mm");

    public Measurement() {
    }

    public Measurement(int id, int userId, int postureData, LocalDateTime timeStamp, Categories categories) {
        this.id = id;
        this.userId = userId;
        this.postureData = postureData;
        this.timeStamp = timeStamp;
        this.categories = categories;
    }

    public String getCategory(int data){
        if (data < 200) {
            return "Suboptimal Alignment";
        } else if (data < 400) {
            return "Transitional Posture";
        } else if (data < 600) {
            return "Neutral Alignment";
        } else if (data < 800) {
            return "Extended Alignment";
        } else {
            return "Hyperextended Alignment";
        }
    }

    public List<Integer> getValues(List<Measurement> measurements) {
        List<Integer> values = new ArrayList<>();
        for (Measurement measurement : measurements) {
            values.add(measurement.getPostureData());
        }
        return values;
    }

    public Measurement(int postureData, LocalDateTime timeStamp) {
        this.postureData = postureData;
        this.timeStamp = timeStamp;
    }

    public int getPostureData() {
        return postureData;
    }

    public void setPostureData(int postureData) {
        this.postureData = postureData;
    }

    public String getTimestamp() {
        return dateFormatter.format(timeStamp);
    }

    public List<String> getTimestamps(List<Measurement> measurements) {
        List<String> timestamps = new ArrayList<>();
        for (Measurement measurement : measurements) {
            timestamps.add(measurement.getTimestamp());
        }
        return timestamps;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public List<String> getCategories(List<Measurement> measurements) {
        List<String> categories = new ArrayList<>();
        for (Measurement measurement : measurements) {
            categories.add(measurement.getCategory(measurement.getPostureData()));
        }
        return categories;
    }

    public void setCategories(Categories categories) {
        this.categories = categories;
    }

    public int getAverage(List<Measurement> measurements){
        int sum = 0;
        for (Measurement measurement : measurements) {
            sum += measurement.getPostureData();
        }
        return sum/measurements.size();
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

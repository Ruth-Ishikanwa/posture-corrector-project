package be.kdg.integration3.spinealign.model.dataprocessing;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Measurement {
    private int postureData;
    private LocalDateTime timeStamp;
    private Categories categories;
    private List<Integer> measurements;
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yy    HH:mm");

    public Measurement(int postureData, LocalDateTime timeStamp) {
        this.postureData = postureData;
        this.timeStamp = timeStamp;
    }

    // This method now matches the posture thresholds from the Arduino code
    public String getCategory(int difference) {
        if (difference > 75) {
            return "Critical Posture";
        } else if (difference > 30) {
            return "Bad Posture";
        } else {
            return "Good Posture";
        }
    }

    public List<Integer> getValues(List<Measurement> measurements) {
        List<Integer> values = new ArrayList<>();
        for (Measurement measurement : measurements) {
            values.add(measurement.getPostureData());
        }
        return values;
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

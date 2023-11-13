package be.kdg.integration3.spinealign.model.devicemanagement;

import be.kdg.integration3.spinealign.model.dataprocessing.PostureData;

public class FlexSensor {
    private int sensorID;
    private int bendMeasurement;
    private PostureData postureData;

    public FlexSensor(int sensorID, int bendMeasurement, PostureData postureData) {
        this.sensorID = sensorID;
        this.bendMeasurement = bendMeasurement;
        this.postureData = postureData;
    }

    public int measureBend() {
        // will measure the bend (received from the serial port of the arduino) and sends it to PostureData class
        return 0;
    }

    public int getSensorID() {
        return sensorID;
    }

    public void setSensorID(int sensorID) {
        this.sensorID = sensorID;
    }

    public int getBendMeasurement() {
        return bendMeasurement;
    }

    public void setBendMeasurement(int bendMeasurement) {
        this.bendMeasurement = bendMeasurement;
    }

    public PostureData getPostureData() {
        return postureData;
    }

    public void setPostureData(PostureData postureData) {
        this.postureData = postureData;
    }

    @Override
    public String toString() {
        return "FlexSensor{" +
                "sensorID=" + sensorID +
                ", bendMeasurement=" + bendMeasurement +
                ", postureData=" + postureData +
                ", measureBend=" + measureBend() +
                '}';
    }
}

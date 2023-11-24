package be.kdg.integration3.spinealign.model.devicemanagement;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

public class FlexSensor {
    private int sensorID;
    private int bendMeasurement;
    private Measurement postureData;

    public FlexSensor(int sensorID, int bendMeasurement, Measurement postureData) {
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

    public Measurement getPostureData() {
        return postureData;
    }

    public void setPostureData(Measurement postureData) {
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

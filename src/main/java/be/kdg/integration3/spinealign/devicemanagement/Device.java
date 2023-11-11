package be.kdg.integration3.spinealign.devicemanagement;

import be.kdg.integration3.spinealign.dataprocessing.PostureData;

public class Device {
    private int deviceID;
    private boolean active = false;
    private FlexSensor flexSensor;

    public int measurementPosture() {
// will receive the measurement from the flex sensor
        int measurement = flexSensor.measureBend();
        return measurement;
    }

}

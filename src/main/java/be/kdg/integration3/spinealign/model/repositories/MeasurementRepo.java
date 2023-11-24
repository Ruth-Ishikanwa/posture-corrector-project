package be.kdg.integration3.spinealign.model.repositories;

import java.util.List;

public interface MeasurementRepo {
    public void createMsmtTable();
    public void insertMeasurements(int data);
    public List<Integer> getLastFiveData();
}

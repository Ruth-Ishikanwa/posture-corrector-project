package be.kdg.integration3.spinealign.model.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;

public interface MeasurementRepo {
    public void createMsmtTable();
    public void insertMeasurements(int data);
    public List<Measurement> getLastFiveData();
    public int getLatestValue();
}

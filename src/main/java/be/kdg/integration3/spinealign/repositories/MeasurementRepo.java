package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface MeasurementRepo {
    public void createMsmtTable();
    public void insertMeasurements(int data);
    public List<Measurement> getData(String username, Date date);
    public int getLatestValue();
    public List<Measurement> getYesterdayData(String username);
}

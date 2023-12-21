package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface MeasurementRepo {
    void createMsmtTable();
    void insertMeasurements(int data);
    List<Measurement> getData(String username, Date date);
    List<Measurement> getYesterdayData(String username);
}

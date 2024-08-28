package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface MeasurementService {
    List<Measurement> getAllMeasurements();
    int calculateAverage(List<Measurement> measurements);
    int calculateYesterdayAverage(String username); // Updated signature
    List<Measurement> getMeasurements(String username, Date date);
    List<Measurement> getYesterdayData(String username);
    List<Measurement> getMeasurementsByDate(LocalDate date);
}
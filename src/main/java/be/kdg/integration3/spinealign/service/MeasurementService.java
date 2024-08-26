package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface MeasurementService {
    List<Measurement> getMeasurements(String username, Date date);
    List<Measurement> getYesterdayData(String username);
}


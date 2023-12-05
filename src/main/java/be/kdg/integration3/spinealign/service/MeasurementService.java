package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

import java.util.List;

public interface MeasurementService {
    List<Measurement> getMeasurements(String username);
    List<Measurement> getYesterdayData(String username);
}

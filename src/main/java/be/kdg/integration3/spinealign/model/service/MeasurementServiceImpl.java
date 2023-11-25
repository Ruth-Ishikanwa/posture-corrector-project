package be.kdg.integration3.spinealign.model.service;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.model.repositories.MeasurementRepo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MeasurementServiceImpl implements MeasurementService{

    private final MeasurementRepo measurementRepo;

    public MeasurementServiceImpl(MeasurementRepo measurementRepo) {
        this.measurementRepo = measurementRepo;
    }
    @Override
    public List<Measurement> getMeasurements() {
        return measurementRepo.getLastFiveData();
    }
}

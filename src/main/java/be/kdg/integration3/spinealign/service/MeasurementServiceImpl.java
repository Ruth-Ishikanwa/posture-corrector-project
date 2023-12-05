package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.repositories.MeasurementRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeasurementServiceImpl implements MeasurementService{

    private final MeasurementRepo measurementRepo;

    public MeasurementServiceImpl(MeasurementRepo measurementRepo) {
        this.measurementRepo = measurementRepo;
    }
    @Override
    public List<Measurement> getMeasurements(String username) {
        return measurementRepo.getData(username);
    }

    @Override
    public List<Measurement> getYesterdayData(String username) {
        if (measurementRepo.getYesterdayData(username) == null) {
            return null;
        }
        return measurementRepo.getYesterdayData(username);
    }
}

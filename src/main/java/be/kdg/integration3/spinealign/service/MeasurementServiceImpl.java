package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.repositories.MeasurementRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

@Service
public class MeasurementServiceImpl implements MeasurementService {

    private final MeasurementRepo measurementRepo;

    @Autowired
    public MeasurementServiceImpl(MeasurementRepo measurementRepo) {
        this.measurementRepo = measurementRepo;
    }

    @Override
    public List<Measurement> getAllMeasurements() {
        return measurementRepo.findAll();
    }

    @Override
    public int calculateAverage(List<Measurement> measurements) {
        return measurements.isEmpty() ? 0 : measurements.stream().mapToInt(Measurement::getPostureData).sum() / measurements.size();
    }

    @Override
    public int calculateYesterdayAverage(String username) {
        List<Measurement> yesterdayMeasurements = measurementRepo.getYesterdayData(username);
        return calculateAverage(yesterdayMeasurements);
    }

    @Override
    public List<Measurement> getMeasurements(String username, Date date) {
        return measurementRepo.getData(username, date);
    }

    @Override
    public List<Measurement> getYesterdayData(String username) {
        return measurementRepo.getYesterdayData(username);
    }

    // New method to get combined real-time and historical data for charts
    @Override
    public List<Measurement> getCombinedDataForChart(int daysBack) {
        List<Measurement> historicalData = measurementRepo.getHistoricalData(daysBack);
        List<Measurement> realTimeData = measurementRepo.getRealTimeData();

        List<Measurement> combinedData = new ArrayList<>(historicalData);
        combinedData.addAll(realTimeData);
        combinedData.sort(Comparator.comparing(Measurement::getTimestamp));

        return combinedData;
    }
}
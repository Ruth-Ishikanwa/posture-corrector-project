package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.service.MeasurementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/usercenter")
public class UserCenterController {
    private static final Logger logger = LoggerFactory.getLogger(UserCenterController.class);
    private final MeasurementService measurementService;

    @Autowired
    public UserCenterController(MeasurementService measurementService) {
        this.measurementService = measurementService;
    }

    @GetMapping
    public String userCenter(Model model) {
        String username = "yourUsername"; // Replace with actual logic to get the username
        List<Measurement> combinedData = measurementService.getCombinedDataForChart(7);

        if (combinedData != null && !combinedData.isEmpty()) {
            combinedData.forEach(measurement -> logger.info("Measurement: {}", measurement));
        } else {
            logger.warn("No data retrieved for the chart.");
        }

        model.addAttribute("measurements", combinedData);
        model.addAttribute("values", combinedData.stream().map(Measurement::getPostureData).toArray());
        model.addAttribute("timestamps", combinedData.stream().map(Measurement::getTimestamp).toArray());
        model.addAttribute("average", measurementService.calculateAverage(combinedData));
        model.addAttribute("yesterdayAverage", measurementService.calculateYesterdayAverage(username));

        return "usercenter";
    }

    @PostMapping("/search")
    public ResponseEntity<String> handleFormSubmission(
            @RequestParam("username") String username,
            @RequestParam("date") String date,
            Model model) {

        logger.info("Received username: {}", username);
        logger.info("Received date: {}", date);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Adjusted date format
        Date formattedDate;

        if (date == null || date.trim().isEmpty()) {
            logger.warn("Date parameter is empty or null. Using current date instead.");
            formattedDate = new Date();
        } else {
            try {
                formattedDate = dateFormat.parse(date);
                logger.info("Date parsed successfully");
            } catch (ParseException e) {
                logger.error("Error parsing date", e);
                return new ResponseEntity<>("{\"success\": false}", HttpStatus.BAD_REQUEST);
            }
        }

        List<Measurement> measurements = measurementService.getMeasurements(username, formattedDate);
        model.addAttribute("measurements", measurements);

        if (!measurements.isEmpty()) {
            model.addAttribute("values", measurements.get(0).getValues(measurements));
            model.addAttribute("timestamps", measurements.get(0).getTimestamps(measurements));
            model.addAttribute("average", measurements.get(0).getAverage(measurements));
            List<Measurement> yesterdayMeasurements = measurementService.getYesterdayData(username);
            if (yesterdayMeasurements != null && !yesterdayMeasurements.isEmpty()) {
                model.addAttribute("yesterdayAverage", yesterdayMeasurements.get(0).getAverage(yesterdayMeasurements));
            } else {
                model.addAttribute("yesterdayAverage", -1);
            }
        } else {
            model.addAttribute("values", Collections.emptyList());
            model.addAttribute("timestamps", Collections.emptyList());
            model.addAttribute("average", -1);
            model.addAttribute("yesterdayAverage", -1);
        }

        return new ResponseEntity<>("{\"success\": true}", HttpStatus.OK);
    }
}

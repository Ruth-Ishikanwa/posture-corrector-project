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
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/usercenter")
public class UserCenterController {
    private static final Logger logger = LoggerFactory.getLogger(UserCenterController.class);
    private final MeasurementService measurementService;

    @Autowired
    public UserCenterController(MeasurementService measurementService) {
        this.measurementService = measurementService;
    }

    private List<Measurement> storedMeasurements;
    private int storedAverage;
    private int storedYesterdayAverage;
    private List<String> storedDates;
    private List<Integer> storedValues;

    @GetMapping
    public String userCenter(Model model) {
        logger.info("Request for usercenter view!");

        // Add attributes to the model
        model.addAttribute("measurements", storedMeasurements);
        model.addAttribute("average", storedAverage);
        model.addAttribute("yesterdayAverage", storedYesterdayAverage);
        model.addAttribute("timestamps", storedDates);
        model.addAttribute("values", storedValues);

        return "usercenter";
    }
    @GetMapping("/posturePercentage")
    public ResponseEntity<Map<String, Double>> getPosturePercentage(Model model) {
        double goodPosturePercentage = calculatePosturePercentage("Neutral Alignment", "Extended Alignment", "Hyperextended Alignment");
        double badPosturePercentage = 100 - goodPosturePercentage;

        Map<String, Double> response = new HashMap<>();
        response.put("goodPosturePercentage", goodPosturePercentage);
        response.put("badPosturePercentage", badPosturePercentage);

        return ResponseEntity.ok(response);
    }


    private double calculatePosturePercentage(String... categories) {
        long count = storedMeasurements.stream()
                .filter(measurement -> {
                    String category = measurement.getCategory(measurement.getPostureData());
                    for (String validCategory : categories) {
                        if (validCategory.equalsIgnoreCase(category)) {
                            return true;
                        }
                    }
                    return false;
                })
                .count();

        return (double) count / storedMeasurements.size() * 100;
    }

    @PostMapping("/search")
    public ResponseEntity<String> handleFormSubmission(
            @RequestParam("username") String username,
            @RequestParam("date") String date,
            Model model) {

        logger.info("Received username: {}", username);
        logger.info("Received date: {}", date);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date formattedDate;

        if (date == null || date.trim().isEmpty()) {
            logger.warn("Date parameter is empty or null. Using current date instead.");
            formattedDate = new Date();
        } else {
            try {
                formattedDate = dateFormat.parse(date);
                logger.info("Date parsed successfully");
                logger.info("Formatted date: {}", formattedDate);
            } catch (ParseException e) {
                logger.error("Error parsing date", e);
                storedMeasurements = Collections.emptyList();
                storedAverage = -1;  // Set a default value or handle accordingly
                storedYesterdayAverage = -1;  // Set a default value or handle accordingly
                return new ResponseEntity<>("{\"success\": true}", HttpStatus.OK);
            }
        }

        storedMeasurements = measurementService.getMeasurements(username, formattedDate);
        storedAverage = storedMeasurements.isEmpty() ? -1 : storedMeasurements.get(0).getAverage(storedMeasurements);
        List<Measurement> yesterdayMeasurements = measurementService.getYesterdayData(username);
        if (yesterdayMeasurements != null && !yesterdayMeasurements.isEmpty()) {
            storedYesterdayAverage = yesterdayMeasurements.get(0).getAverage(yesterdayMeasurements);
        } else {
            storedYesterdayAverage = -1;
            logger.warn("No measurements found for yesterday for user: {}", username);
        }
        logger.info("Yesterday measurements size: {}", yesterdayMeasurements.size());
        logger.info("Yesterday average: {}", storedYesterdayAverage);

        storedValues = storedMeasurements.isEmpty() ? Collections.emptyList() : storedMeasurements.get(0).getValues(storedMeasurements);
        storedDates = storedMeasurements.isEmpty() ? Collections.emptyList() : storedMeasurements.get(0).getTimestamps(storedMeasurements);

        return new ResponseEntity<>("{\"success\": true}", HttpStatus.OK);
    }
}
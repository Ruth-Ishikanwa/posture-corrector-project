package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.repositories.MeasurementRepo;
import be.kdg.integration3.spinealign.service.MeasurementService;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
        logger.info("request for usercenter view!");
        return "usercenter";
    }

    @PostMapping("/search")
    public String handleFormSubmission(@RequestParam("username") String username, @RequestParam("date") LocalDate date, Model model) {
        // Handle form submission with the provided username
        if (date == null) {
            date = LocalDate.now();
        }
        List<Measurement> measurements = measurementService.getMeasurements(username, date);
        int average = measurements.get(0).getAverage(measurements);
        List<Measurement> yesterdayMeasurements = measurementService.getYesterdayData(username);
        if (yesterdayMeasurements != null) {
            int yesterdayAverage = yesterdayMeasurements.get(0).getAverage(yesterdayMeasurements);
            model.addAttribute("yesterdayAverage", yesterdayAverage);
        } else {
            model.addAttribute("yesterdayAverage", "No data available");
        }
        model.addAttribute("measurements", measurements);
        model.addAttribute("average", average);
        return "usercenter";
    }
}
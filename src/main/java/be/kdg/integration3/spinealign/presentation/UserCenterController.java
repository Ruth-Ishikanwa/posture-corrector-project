package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.service.MeasurementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UserCenterController {

    private final MeasurementService measurementService;

    @Autowired
    public UserCenterController(MeasurementService measurementService) {
        this.measurementService = measurementService;
    }

    @GetMapping("/usercenter")
    public String userCenter(Model model) {
        String username = "yourUsername"; // Replace with actual logic to get the username

        // Fetch all historical data
        List<Measurement> measurements = measurementService.getAllMeasurements();
        model.addAttribute("measurements", measurements);

        // Add attributes for the graph and statistics
        model.addAttribute("values", measurements.stream().map(Measurement::getPostureData).toArray());
        model.addAttribute("timestamps", measurements.stream().map(Measurement::getTimestamp).toArray());
        model.addAttribute("average", measurementService.calculateAverage(measurements));
        model.addAttribute("yesterdayAverage", measurementService.calculateYesterdayAverage(username)); // Pass the username

        return "usercenter";  // Return to the usercenter HTML page
    }
}
package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.model.repositories.MeasurementJDBCRepo;
import be.kdg.integration3.spinealign.model.repositories.MeasurementRepo;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class UserCenterController {
    private static final Logger logger = LoggerFactory.getLogger(UserCenterController.class);
    private final MeasurementRepo measurement;

    @Autowired
    public UserCenterController(MeasurementRepo measurement) {
        this.measurement = measurement;
    }

    @GetMapping("/usercenter")
    public String userCenter(HttpSession session) {
        logger.info("Request for user center view!");
        return "usercenter";
    }

    @GetMapping("/measurements")
    public String getMeasurements(Model model) {
        List<Integer> measurements = measurement.getLastFiveData();
        model.addAttribute("measurements", measurements);
        return "measurements";
    }
}

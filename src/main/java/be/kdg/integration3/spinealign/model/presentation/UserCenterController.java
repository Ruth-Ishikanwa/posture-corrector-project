package be.kdg.integration3.spinealign.model.presentation;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.model.repositories.MeasurementRepo;
import be.kdg.integration3.spinealign.model.service.MeasurementService;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/usercenter")
public class UserCenterController {
    private static final Logger logger = LoggerFactory.getLogger(UserCenterController.class);
    private final MeasurementService measurementService;

    public UserCenterController(MeasurementService measurementService) {
        this.measurementService = measurementService;
    }

    @GetMapping
    public String getMeasurements(Model model) {
        List<Measurement> measurements = measurementService.getMeasurements();
        model.addAttribute("measurements", measurements);
        return "usercenter";
    }

    @GetMapping
    public String userCenter(HttpSession session) {
        logger.info("Request for user center view!");
        return "usercenter";
    }
}

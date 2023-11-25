package be.kdg.integration3.spinealign.model.presentation;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ServicesController {
    Logger logger = LoggerFactory.getLogger(ServicesController.class);

    @RequestMapping("/services")
    public String services(HttpSession session) {
        logger.info("request for services view!");
        return "services";
    }
}

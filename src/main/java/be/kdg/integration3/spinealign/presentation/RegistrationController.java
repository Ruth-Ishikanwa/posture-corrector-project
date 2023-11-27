package be.kdg.integration3.spinealign.presentation;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

public class RegistrationController {
    Logger logger = LoggerFactory.getLogger(RegistrationController.class);
    @RequestMapping("/register")
    public String services(HttpSession session) {
        logger.info("request for registration view!");
        return "register";
    }
}

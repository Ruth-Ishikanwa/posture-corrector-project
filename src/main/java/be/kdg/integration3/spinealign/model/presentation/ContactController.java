package be.kdg.integration3.spinealign.model.presentation;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ContactController {
    Logger logger = LoggerFactory.getLogger(ContactController.class);

    @RequestMapping("/contact")
    public String contact(HttpSession session) {
        logger.info("request for contact view!");
        return "contact";
    }
}

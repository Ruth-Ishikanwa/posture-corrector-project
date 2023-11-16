package be.kdg.integration3.spinealign.presentation;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class UserCenterController {
    Logger logger = LoggerFactory.getLogger(HomeController.class);
    @RequestMapping("/usercenter")
    public String usercenter(HttpSession session) {
        logger.info("request for user center view!");
        return "usercenter";
    }
}

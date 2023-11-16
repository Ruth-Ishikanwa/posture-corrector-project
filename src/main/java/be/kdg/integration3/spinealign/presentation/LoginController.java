package be.kdg.integration3.spinealign.presentation;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class LoginController {
    Logger logger = LoggerFactory.getLogger(HomeController.class);
@GetMapping
    public String login(HttpSession session) {
        logger.info("request for login view!");
        return "login";
    }
//    @PostMapping("/loggedin")
//    public String loggedin(HttpSession session) {
//        logger.info("request for loggedin view!");
//        return "loggedin";
//    }
}

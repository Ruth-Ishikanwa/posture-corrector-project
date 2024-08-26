package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/login")
public class LoginController {
    Logger logger = LoggerFactory.getLogger(LoginController.class);
    private final UserService userService;

    @Autowired
    public LoginController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping
    public String login(Model model) {
        logger.info("request for login view!");
        return "login";
    }

    @PostMapping("/signup")  // Adjust the endpoint URL as needed
    public ResponseEntity<String> createNewUserAccount(@RequestParam("signupUsername") String username,
                                                       @RequestParam("signupPassword") String password) {
        try {
            userService.createAccount(username, password);
            logger.info("New user account created for: " + username);
            return new ResponseEntity<>("{\"success\": true}", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error creating user account", e);
            return new ResponseEntity<>("{\"success\": false, \"message\": \"This username already exists!\"}", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/loginUser")
    public ResponseEntity<String> login(@RequestParam("username") String username, @RequestParam("password") String password, HttpSession session) {
        try {
            userService.login(username, password);
            session.setAttribute("username", username);
            return new ResponseEntity<>("{\"success\": true}", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("{\"success\": false, \"message\": \"Invalid username or password!\"}", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}

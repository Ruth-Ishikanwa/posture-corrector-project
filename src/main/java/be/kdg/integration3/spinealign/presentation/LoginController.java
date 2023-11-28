package be.kdg.integration3.spinealign.presentation;

import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;
import be.kdg.integration3.spinealign.model.usermanagement.User;
import be.kdg.integration3.spinealign.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/login")
public class LoginController {
    Logger logger = LoggerFactory.getLogger(LoginController.class);
    private UserService userService;

    @Autowired
    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String login(Model model, HttpSession session) {
        logger.info("request for login view!");
        UserViewModel userViewModel = new UserViewModel();
        model.addAttribute("user", userViewModel);
        return "login";
    }

//    @PostMapping
//    public String createNewUserAccount(@RequestParam("signupUsername") String username, @RequestParam("signupPassword") String password) {
//        userService.createAccount(username, password);
//        logger.info("New user account created for: " + username);
//        return "login";
//    }

//    @PostMapping
//    public String createNewUserAccount(@RequestParam("signupUsername") String username, @RequestParam("signupPassword") String password,
//                                       HttpSession session) {
//        // Retrieve values from localStorage
//        String storedUsername = (String) session.getAttribute("signupUsername");
//        String storedPassword = (String) session.getAttribute("signupPassword");
//
//        // Use the stored values for account creation
//        userService.createAccount(storedUsername, storedPassword);
//
//        // Clear localStorage values to avoid unwanted reuse
//        session.removeAttribute("signupUsername");
//        session.removeAttribute("signupPassword");
//
//        logger.info("New user account created for: " + storedUsername);
//        return "login";
//    }

//    @PostMapping("/signup")  // Adjust the endpoint URL as needed
//    public ResponseEntity<String> createNewUserAccount(@RequestParam("signupUsername") String username,
//                                                       @RequestParam("signupPassword") String password) {
//        try {
//            userService.createAccount(username, password);
//            logger.info("New user account created for: " + username);
//            return new ResponseEntity<>("{\"success\": true}", HttpStatus.OK);
//        } catch (Exception e) {
//            logger.error("Error creating user account", e);
//            return new ResponseEntity<>("{\"success\": false, \"message\": \"Error creating user account\"}", HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }

    @PostMapping("/signup")
    public String createNewUserAccount(@ModelAttribute("user") UserViewModel userViewModel, Model model, HttpSession session) {
        logger.info("creating a new user account");
        User user = new User(
                userViewModel.getUsername(),
                userViewModel.getPassword()
        );
        userService.createAccount(user);
        model.addAttribute("user", userViewModel);
        return "login";
    }
}
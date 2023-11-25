package be.kdg.integration3.spinealign.model.presentation;

import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ProductController {
    Logger logger= LoggerFactory.getLogger(ProductController.class);
    @RequestMapping("/product")
    public String product(HttpSession session) {
        logger.info("request for products view!");
        return "product";
    }
}

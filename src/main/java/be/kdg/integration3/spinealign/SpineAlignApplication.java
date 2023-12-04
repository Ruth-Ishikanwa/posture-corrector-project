package be.kdg.integration3.spinealign;

import be.kdg.integration3.spinealign.model.dataprocessing.JavaReceiver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpineAlignApplication {

    public static void main(String[] args) {
        JavaReceiver javaReceiver = new JavaReceiver();
        SpringApplication.run(SpineAlignApplication.class, args);
        javaReceiver.run();
    }

}

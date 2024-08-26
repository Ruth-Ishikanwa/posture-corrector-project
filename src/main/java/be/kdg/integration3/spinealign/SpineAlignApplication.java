package be.kdg.integration3.spinealign;

import be.kdg.integration3.spinealign.model.dataprocessing.JavaReceiver;
import be.kdg.integration3.spinealign.repositories.MeasurementRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpineAlignApplication {


    public static void main(String[] args) throws Exception {
        ConfigurableApplicationContext context = SpringApplication.run(SpineAlignApplication.class, args);

        // Retrieve necessary dependencies from the Spring context
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        MeasurementRepo measurementRepo = context.getBean(MeasurementRepo.class);

        // Create JavaReceiver instance and provide dependencies
        JavaReceiver javaReceiver = new JavaReceiver(jdbcTemplate, measurementRepo);

        javaReceiver.run();
    }

}

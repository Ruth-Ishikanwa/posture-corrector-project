package be.kdg.integration3.spinealign.model.dataprocessing;

import java.util.Scanner;

import be.kdg.integration3.spinealign.repositories.MeasurementRepo;
import com.fazecast.jSerialComm.SerialPort;

import java.io.InputStream;

import be.kdg.integration3.spinealign.repositories.MeasurementJDBCRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class JavaReceiver /*implements CommandLineRunner*/ {

    private JdbcTemplate jdbcTemplate;
    private MeasurementRepo measurementRepo;

    // @Autowired
    public JavaReceiver(JdbcTemplate jdbcTemplate, MeasurementRepo measurementRepo) {
        this.jdbcTemplate = jdbcTemplate;
        this.measurementRepo = measurementRepo;
    }


    //@Override
    public void run(String... args) throws Exception {

        // Open the COM3 port
//        SerialPort arduinoPort = SerialPort.getCommPort("cu.usbmodem1101");

        SerialPort arduinoPort = SerialPort.getCommPort("cu.usbmodem146101");

        int previousValue = 0;

        arduinoPort.setComPortParameters(9600, 8, 1, 0); // Make sure to match the Arduino baud rate
        arduinoPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 0, 0);

        if (arduinoPort.openPort()) {
            System.out.println("Arduino port opened successfully.");

            InputStream inputStream = arduinoPort.getInputStream();
            Scanner scanner = new Scanner(inputStream);

            try {
                while (true) {
                    if (scanner.hasNextLine()) {
                        int newValue = scanner.nextInt();
                        if (newValue > 1024) {
                            continue;
                        }
                        int difference = newValue - previousValue;
                        if (difference > 400) {
                            continue;
                        } else {
                            measurementRepo.insertMeasurements(newValue);
                            System.out.println(newValue);
                        }
                        previousValue = newValue;
                    }
                }
            } finally {
                scanner.close();
                arduinoPort.closePort();
                System.out.println("Arduino port closed.");
            }
        } else {
            System.out.println("Failed to open Arduino port.");
        }
    }
}
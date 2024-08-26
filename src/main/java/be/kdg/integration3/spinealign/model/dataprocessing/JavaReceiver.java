package be.kdg.integration3.spinealign.model.dataprocessing;

import java.util.Scanner;
import be.kdg.integration3.spinealign.repositories.MeasurementRepo;
import com.fazecast.jSerialComm.SerialPort;
import java.io.InputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class JavaReceiver {

    private JdbcTemplate jdbcTemplate;
    private MeasurementRepo measurementRepo;

    @Autowired
    public JavaReceiver(JdbcTemplate jdbcTemplate, MeasurementRepo measurementRepo) {
        this.jdbcTemplate = jdbcTemplate;
        this.measurementRepo = measurementRepo;
    }

    public void run(String... args) throws Exception {
        SerialPort[] availablePorts = SerialPort.getCommPorts();
        System.out.println("Available ports:");
        for (SerialPort port : availablePorts) {
            System.out.println(port.getSystemPortName());
        }

        SerialPort arduinoPort = SerialPort.getCommPort("COM5");  // Replace "COM5" with your actual port

        int previousValue = 0;

        arduinoPort.setComPortParameters(9600, 8, 1, 0); // Match Arduino baud rate
        arduinoPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 0, 0);

        if (arduinoPort.openPort()) {
            System.out.println("Arduino port opened successfully.");

            InputStream inputStream = arduinoPort.getInputStream();
            Scanner scanner = new Scanner(inputStream);

            try {
                while (true) {
                    if (scanner.hasNextLine()) {
                        String line = scanner.nextLine().trim();
                        try {
                            // Only process integer data
                            int newValue = Integer.parseInt(line);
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
                        } catch (NumberFormatException e) {
                            // Skip non-integer data
                            System.out.println("Received non-integer data: " + line);
                        }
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

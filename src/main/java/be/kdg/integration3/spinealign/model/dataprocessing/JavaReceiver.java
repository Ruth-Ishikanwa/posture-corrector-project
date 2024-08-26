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

    private final JdbcTemplate jdbcTemplate;
    private final MeasurementRepo measurementRepo;

    @Autowired
    public JavaReceiver(JdbcTemplate jdbcTemplate, MeasurementRepo measurementRepo) {
        this.jdbcTemplate = jdbcTemplate;
        this.measurementRepo = measurementRepo;
    }

    public void run(String... args) throws Exception {
        // Detect available serial ports and log them
        SerialPort[] availablePorts = SerialPort.getCommPorts();
        System.out.println("Available ports:");
        for (SerialPort port : availablePorts) {
            System.out.println(port.getSystemPortName());
        }

        // Open the correct COM port - replace with your correct port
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
                        String line = scanner.nextLine().trim();  // Read the entire line
                        System.out.println("Received data: " + line);  // Log the received data
                        if (line.matches("\\d+")) {  // Check if the line is numeric
                            try {
                                int newValue = Integer.parseInt(line);  // Parse the integer
                                if (newValue > 1024) {  // Assuming the sensor values should not exceed 1024
                                    System.out.println("Received value out of range: " + newValue);
                                    continue;
                                }
                                int difference = newValue - previousValue;
                                if (Math.abs(difference) > 1200) {  // Assuming sudden jumps are noise
                                    System.out.println("Ignoring sudden jump in value: " + difference);
                                    continue;
                                } else {
                                    measurementRepo.insertMeasurements(newValue);
                                    System.out.println("Stored value: " + newValue);
                                }
                                previousValue = newValue;
                            } catch (NumberFormatException e) {
                                System.out.println("Error parsing numeric value: " + line);
                            }
                        } else {
                            // Handle or log non-numeric data
                            System.out.println("Received non-numeric data: " + line);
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

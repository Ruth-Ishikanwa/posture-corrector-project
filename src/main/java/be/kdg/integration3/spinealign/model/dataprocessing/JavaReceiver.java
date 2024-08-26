package be.kdg.integration3.spinealign.model.dataprocessing;

import java.util.Scanner;
import be.kdg.integration3.spinealign.repositories.MeasurementRepo;
import com.fazecast.jSerialComm.SerialPort;
import java.io.InputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class JavaReceiver implements CommandLineRunner {

    private final MeasurementRepo measurementRepo;

    @Autowired
    public JavaReceiver(MeasurementRepo measurementRepo) {
        this.measurementRepo = measurementRepo;
    }

    @Override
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
                        int newValue = scanner.nextInt();
                        if (newValue > 1024) {  // Assuming the sensor values should not exceed 1024
                            continue;
                        }
                        int difference = newValue - previousValue;
                        if (Math.abs(difference) > 400) {  // Assuming sudden jumps are noise
                            continue;
                        } else {
                            measurementRepo.insertMeasurements(newValue);
                            System.out.println("Stored value: " + newValue);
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

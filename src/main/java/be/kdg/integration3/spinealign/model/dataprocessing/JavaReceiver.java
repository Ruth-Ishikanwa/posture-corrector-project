package be.kdg.integration3.spinealign.model.dataprocessing;

import java.io.*;
import java.net.*;
import java.util.Scanner;

import be.kdg.integration3.spinealign.model.repositories.MeasurementRepo;
import com.fazecast.jSerialComm.SerialPort;
import java.io.InputStream;
import be.kdg.integration3.spinealign.model.repositories.MeasurementJDBCRepo;

public class JavaReceiver {

    public static void main(String[] args) {
        MeasurementRepo measurementRepo = new MeasurementJDBCRepo("jdbc:h2:file:./db/spinealigndb");
        // Open the COM3 port
//        SerialPort arduinoPort = SerialPort.getCommPort("cu.usbmodem1101");

        SerialPort arduinoPort = SerialPort.getCommPort("cu.usbmodem212201");

        arduinoPort.setComPortParameters(9600, 8, 1, 0); // Make sure to match the Arduino baud rate
        arduinoPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 0, 0);

        if (arduinoPort.openPort()) {
            System.out.println("Arduino port opened successfully.");

            // Create input stream to read data from the Arduino
            InputStream inputStream = arduinoPort.getInputStream();
            Scanner scanner = new Scanner(inputStream);

            try {
                while (true) {
                    if (scanner.hasNextLine()) {
                        int line = scanner.nextInt();
                        System.out.println(line);
                        measurementRepo.insertMeasurements(line);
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
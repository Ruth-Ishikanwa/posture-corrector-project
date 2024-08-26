#include <Arduino.h>

const int flexPin = A0;  // Pin connected to the flex sensor
int goodPostureValue;    // Variable to store the calibrated good posture value

void setup() {
  Serial.begin(9600);  // Initialize serial communication at 9600 baud
  pinMode(flexPin, INPUT);
  calibratePosture();  // Calibrate the good posture value
}

void loop() {
  int ADCflex = analogRead(flexPin);  // Read the value from the flex sensor
  Serial.println(ADCflex);  // Send the flex sensor value to the serial port
  delay(1000);  // Delay for readability and to avoid flooding the serial port
}

void calibratePosture() {
  Serial.println("Calibrating... Please maintain a good posture.");
  delay(5000);  // Allow 5 seconds to maintain the posture
  goodPostureValue = analogRead(flexPin);
  Serial.print("Calibrated Good Posture Value: ");
  Serial.println(goodPostureValue);
}

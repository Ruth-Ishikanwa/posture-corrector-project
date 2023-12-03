const int flexPin = A0;

void setup() {
  Serial.begin(9600);
	pinMode(flexPin, INPUT);
}

void loop() {
  
  int ADCflex = analogRead(flexPin);         
  //Serial.println("Flex level: " + String(ADCflex));
  Serial.println(ADCflex);
  
  delay(800);
}


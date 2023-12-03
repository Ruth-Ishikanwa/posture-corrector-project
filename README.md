## Hello everyone!

## We're SpineAlign and this is our project.
### We are:

    Amal Laassikri
    Gaëlle Clement
    Nathan van Nieuwstadt
    Ruth Ishikanwa

# Software Delivery Requirements
### Installation and/or configuration instructions
The only thing needed is the [jSerialComm.jar](https://github.com/Fazecast/jSerialComm/releases).
#### Steps
1. Download the jSerialComm version 2.10.4 from the embedded URL above and remember the location of your download.
2. Open the project and go to Project Structure.
3. Click on libraries and click on the right most plus symbol.
4. Go to the location of the jSerialComm.jar file and click on it.
5. Click on OK.

### Dependencies 
- spring-boot-starter-thymeleaf: used for dynamic HTML pages (added by default).
- spring-boot-starter-web: necessary for building a web application using Spring (added by default).
- spring-boot-devtools: if files change, application restarts automatically; so it provides development-time features (added by default).
- spring-boot-starter-test: includes JUnit and Spring Test for testing the application (added by default).
- org.webjars:bootstrap:5.3.2: CSS framework to create responsive web pages (added by default).
- spring-boot-starter-jdbc: to work with relational databases using JDBC templates in our Spring Boot application.
- com.h2database:h2: since the set up of a local h2 database was easy, we chose to work with it.
- com.fazecast:jSerialComm:2.10.4: with the downloading of the previously mentioned jSerialComm.jar file, this dependency is added. The use for this dependency will be explained right below.

### Documentation of the Interface with the Arduino


# Arduino delivery requirements
created by: Gaëlle Clement

### Installation and/or configuration instructions
The only thing needed to run the Arduino code is either the arduino IDE or VSCode with the PlatformIO extension.
All that's needed is to open the code in the IDE and upload it to the Arduino.
In this project, the Arduino code provided is a .ino file, which is the default file type for Arduino IDE.
When opening in VSCode, the Arduino.h library needs to be included.

### Hardware (sensor) specifications
The only extra sensor used is a flex sensor, which is a plastic strip with carbon inside. 
When the strip detects external pressure, the resistance changes. 

### Libraries used
There are no extra libraries used besides the standard Arduino libraries.
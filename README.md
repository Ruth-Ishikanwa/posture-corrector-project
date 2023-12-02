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
- com.h2database:h2: since we created our H2 database, we added this dependency to be able to actually have that database.
- com.fazecast:jSerialComm:2.10.4: with the downloading of the previously mentioned jSerialComm.jar file, this dependency is added. The use for this dependency will be explained in the Documentation of the Interface with the Arduino.

### Documentation of the Interface with the Arduino


# Arduino delivery requirements
created by: Gaëlle Clement
reviewed by: Nathan van Nieuwstadt

### Installation and/or configuration instructions

### Hardware (sensor) specifications

### Libraries used

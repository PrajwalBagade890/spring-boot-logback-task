# Spring Boot Logback File Logging

## Requirements
Java 17+ and Maven 3.6.3+.

## Run
From the project directory:

```bash
mvn clean package
mvn spring-boot:run
```

Open http://localhost:8080/api/logs or send GET in Postman.
Expected response: `Logging task successful`.

## Verify
Open `logs/application.log` (relative to the working directory). Expected message fragments:

- INFO Controller INFO: request received
- DEBUG Service DEBUG: processing request
- INFO Service INFO: request processed

Controller DEBUG must not appear. Stop with Ctrl+C, restart and repeat to verify logs append to the file.

## Configuration
`src/main/resources/logback-spring.xml` defines a RollingFileAppender (a file appender with rolling support), daily or 10 MB rotation, 30-day history and 1 GB archive cap. Service package uses DEBUG, controller uses INFO, root uses INFO and references FILE and CONSOLE. Archives appear under logs/archive after rollover.

No database is required. Expected output is illustrative; actual logs are generated at runtime.

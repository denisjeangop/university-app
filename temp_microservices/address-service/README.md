# Address Service

Spring Boot application for managing addresses in the university application system.

## Project Details
- **Spring Boot Version**: 2.4.2
- **Java Version**: 11
- **Build Tool**: Maven

## Dependencies
- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- MySQL Connector Java
- H2 Database (for testing)
- Spring Boot Starter Test

## Database Configuration
The application is configured to use MySQL database for production. For testing, it uses H2 in-memory database.

### Production Configuration (MySQL)
Update the following properties in `src/main/resources/application.properties`:
- Database URL: `jdbc:mysql://localhost:3306/address_db`
- Username: `root`
- Password: `password`

### Test Configuration (H2)
Test configuration uses H2 in-memory database automatically configured in `src/test/resources/application.properties`.

## Running the Application
```bash
mvn spring-boot:run
```

The application will start on port 8080.

## Building the Application
```bash
mvn clean install
```

## Testing
```bash
mvn test
```

## Available Tasks
- **Spring Boot Run**: Launches the application in development mode
- **Maven Test**: Runs all unit tests

## Project Structure
```
src/
├── main/
│   ├── java/
│   │   └── com/example/addressservice/
│   │       └── AddressServiceApplication.java
│   └── resources/
│       └── application.properties
└── test/
    ├── java/
    │   └── com/example/addressservice/
    │       └── AddressServiceApplicationTests.java
    └── resources/
        └── application.properties
```
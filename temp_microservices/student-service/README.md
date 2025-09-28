# Student Service

This is a Spring Boot microservice for managing students in the university application.

## Features

- Student management
- REST API endpoints
- JPA/Hibernate integration
- MySQL database support
- H2 database for testing

## Configuration

The service uses the same database configuration as the address-service:
- MySQL for production
- H2 for testing

## Running the Application

```bash
mvn spring-boot:run
```

## Testing

```bash
mvn test
```
# Eureka Server

This is a Spring Cloud Eureka Server for service discovery in the university application microservices architecture.

## Configuration

- **Port**: 8761 (default Eureka port)
- **Application Name**: eureka-server

## Running the Application

```bash
mvn spring-boot:run
```

## Access

Once running, you can access the Eureka Dashboard at:
```
http://localhost:8761
```

## Purpose

This server acts as a service registry where all microservices (student-service, address-service, etc.) will register themselves for service discovery.
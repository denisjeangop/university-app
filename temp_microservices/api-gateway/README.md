# API Gateway

This is a Spring Cloud Gateway for routing requests to microservices in the university application.

## Configuration

- **Port**: 9090
- **Application Name**: api-gateway
- **Eureka Server**: http://localhost:8761/eureka

## Dependencies

- Spring Cloud Gateway
- Eureka Client for service discovery

## Running the Application

```bash
mvn spring-boot:run
```

## Access

Once running, the API Gateway will be available at:
```
http://localhost:9090
```

## Purpose

This gateway acts as a single entry point for all microservice requests, providing routing, load balancing, and cross-cutting concerns like authentication and logging.
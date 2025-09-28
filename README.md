# University App - Microservices Architecture Migration

Este repositorio demuestra la evolución de una aplicación universitaria desde una arquitectura monolítica hacia microservicios.

## 📁 Estructura del Proyecto

### Rama `main` - Aplicación Monolítica
```
university-monolithic-app/
├── src/main/java/com/djg/
│   ├── entity/          # Student, Address entities
│   ├── repository/      # JPA repositories
│   ├── service/         # Business logic
│   └── controller/      # REST endpoints
└── application.properties
```

### Rama `feature/microservices-architecture` - Microservicios
```
├── eureka-server/           # Service Discovery (Puerto 8761)
├── api-gateway/            # API Gateway (Puerto 9090)
├── student-service/        # Gestión de estudiantes (Puerto 8081)
├── address-service/        # Gestión de direcciones (Puerto 8082/8083)
├── docker-compose-zipkin.yml # Distributed Tracing
└── start-zipkin.bat        # Script para Zipkin
```

## 🚀 Tecnologías Utilizadas

### Monolito (main)
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL
- Maven

### Microservicios (feature branch)
- **Service Discovery**: Netflix Eureka
- **API Gateway**: Spring Cloud Gateway
- **Service Communication**: OpenFeign
- **Load Balancing**: Spring Cloud LoadBalancer
- **Circuit Breaker**: Resilience4j
- **Distributed Tracing**: Micrometer + Zipkin
- **Monitoring**: Spring Boot Actuator

## 🏗️ Arquitectura

### Monolítica
```
Cliente ↔ Spring Boot App ↔ MySQL
```

### Microservicios
```
Cliente ↔ API Gateway ↔ [Student Service, Address Service] ↔ MySQL
                ↓
        Eureka (Service Discovery)
                ↓
        Zipkin (Distributed Tracing)
```

## 📚 Propósito Educativo

Este repositorio sirve como:
- Ejemplo de **migración progresiva** de monolito a microservicios
- Demostración de **patrones de microservicios**
- Implementación de **observabilidad** y **resiliencia**
- Casos de uso de **Spring Cloud**

## 🔧 Cómo Ejecutar

Consulta el README específico en cada rama para instrucciones detalladas de ejecución.
# University App - Monolithic to Microservices Migration

Este repositorio demuestra la evolución de una aplicación universitaria desde una arquitectura monolítica hacia microservicios.

## 📁 Estructura del Repositorio

### 🌿 Rama `main`
Contiene la **aplicación monolítica original**:
- `university-monolithic-app/` - Aplicación Spring Boot monolítica completa

### 🌿 Rama `feature/microservices-migration`
Contiene la **arquitectura de microservicios**:
- `eureka-server/` - Servidor de descubrimiento de servicios
- `api-gateway/` - Gateway de API para enrutamiento
- `student-service/` - Microservicio para gestión de estudiantes
- `address-service/` - Microservicio para gestión de direcciones
- `docker-compose-zipkin.yml` - Infraestructura de tracing distribuido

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
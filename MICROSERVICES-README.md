# Microservices Architecture

## University App - Microservices Implementation

This branch contains the complete migration from monolithic to microservices architecture.

### Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                    MICROSERVICES ECOSYSTEM                     │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌─────────────┐    ┌──────────────┐    ┌─────────────────────┐ │
│  │   CLIENT    │───▶│ API GATEWAY  │───▶│   EUREKA SERVER     │ │
│  │             │    │   :9090      │    │       :8761         │ │
│  └─────────────┘    └──────────────┘    └─────────────────────┘ │
│                              │                                  │
│                              ▼                                  │
│  ┌─────────────────┐    ┌─────────────────┐                    │
│  │ STUDENT SERVICE │    │ ADDRESS SERVICE │                    │
│  │     :8081       │    │   :8082, :8083  │                    │
│  │                 │    │                 │                    │
│  │ • JPA/Hibernate │    │ • JPA/Hibernate │                    │
│  │ • Feign Client  │    │ • REST API      │                    │
│  │ • Circuit Break.│    │ • Load Balanced │                    │
│  │ • Distributed   │    │ • Distributed   │                    │
│  │   Tracing       │    │   Tracing       │                    │
│  └─────────────────┘    └─────────────────┘                    │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

### Services

#### 1. **Eureka Server** `:8761`
- Service Discovery and Registration
- Health Monitoring
- Load Balancing coordination

#### 2. **API Gateway** `:9090`
- Single entry point for all requests
- Service routing and load balancing
- Cross-cutting concerns (auth, logging, monitoring)
- Distributed tracing coordination

#### 3. **Student Service** `:8081`
- Student management business logic
- Integration with Address Service via Feign Client
- Circuit breaker patterns for resilience
- Distributed tracing and monitoring

#### 4. **Address Service** `:8082, :8083`
- Address management business logic
- Multiple instances for load balancing
- Database operations for address entities
- Distributed tracing integration

### Key Technologies

#### **Service Discovery**
- Netflix Eureka for service registry
- Auto-registration and health checks
- Dynamic service discovery

#### **API Gateway**
- Spring Cloud Gateway
- Automatic routing based on service discovery
- Load balancing with multiple service instances

#### **Inter-Service Communication**
- OpenFeign for declarative REST clients
- Communication through API Gateway
- Circuit breaker patterns with Resilience4J

#### **Monitoring & Observability**
- Distributed tracing with Micrometer + Zipkin
- Spring Boot Actuator for health checks and metrics
- Correlation IDs across all services
- Circuit breaker monitoring

#### **Resilience Patterns**
- Circuit Breaker (Resilience4J)
- Retry mechanisms
- Fallback methods
- Bulkhead isolation

### Getting Started

#### Prerequisites
- Java 17
- MySQL Database
- Docker (for Zipkin)
- Maven

#### Start Order
1. **Zipkin Server**
   ```bash
   docker-compose -f docker-compose-zipkin.yml up -d
   ```

2. **Eureka Server** (Port 8761)
   ```bash
   cd eureka-server
   mvn spring-boot:run
   ```

3. **Address Service** (Port 8082)
   ```bash
   cd address-service
   mvn spring-boot:run
   ```

4. **API Gateway** (Port 9090)
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```

5. **Student Service** (Port 8081)
   ```bash
   cd student-service
   mvn spring-boot:run
   ```

#### Verification
- **Eureka Dashboard**: http://localhost:8761
- **Zipkin Dashboard**: http://localhost:9411
- **API Gateway Health**: http://localhost:9090/actuator/health

### API Endpoints

#### Through API Gateway (Recommended)
```bash
# Student Operations
GET  http://localhost:9090/student-service/api/student/getById/1
POST http://localhost:9090/student-service/api/student/create

# Address Operations  
GET  http://localhost:9090/address-service/api/address/getById/1
POST http://localhost:9090/address-service/api/address/create
```

#### Direct Service Access (For Testing)
```bash
# Student Service Direct
GET http://localhost:8081/api/student/getById/1

# Address Service Direct
GET http://localhost:8082/api/address/getById/1
GET http://localhost:8083/api/address/getById/1  # Load balanced instance
```

### Configuration Files

#### Database Configuration
All services use the same MySQL database with different schemas:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/university
spring.datasource.username=root
spring.datasource.password=admin
```

#### Eureka Configuration
```properties
eureka.client.service-url.defaultZone=http://localhost:8761/eureka
```

#### Tracing Configuration
```properties
management.tracing.sampling.probability=1.0
management.zipkin.tracing.endpoint=http://localhost:9411/api/v2/spans
```

### Architecture Benefits

1. **Scalability**: Each service can be scaled independently
2. **Resilience**: Circuit breakers and fallback mechanisms
3. **Observability**: Complete distributed tracing and monitoring
4. **Flexibility**: Services can be developed and deployed independently
5. **Technology Diversity**: Each service can use different technologies if needed

### Migration Path

This microservices implementation demonstrates the evolution from:

**Monolithic Application** (`main` branch)
- Single deployable unit
- Shared database
- Tight coupling between components

**↓ MIGRATION ↓**

**Microservices Architecture** (`feature/microservices` branch)  
- Independent deployable services
- Service-specific databases
- Loose coupling via REST APIs
- Distributed system patterns

### Development Workflow

1. **Feature Development**: Work on individual services
2. **Testing**: Use contract testing between services
3. **Integration**: Test full workflows through API Gateway
4. **Monitoring**: Use Zipkin traces to identify performance issues
5. **Deployment**: Deploy services independently

### Troubleshooting

#### Common Issues

1. **Services not registering with Eureka**
   - Check Eureka server is running on 8761
   - Verify network connectivity
   - Check application.properties configuration

2. **Circuit breaker activation**
   - Check target service health
   - Verify Feign Client configuration
   - Review timeout settings

3. **Tracing not working**
   - Ensure Zipkin is running on 9411
   - Check tracing configuration in all services
   - Verify sampling probability settings

#### Monitoring Commands
```bash
# Check service health
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
curl http://localhost:9090/actuator/health

# View registered services
curl http://localhost:8761/eureka/apps

# Check circuit breaker status
curl http://localhost:8081/actuator/circuitbreakers
```

---

**This microservices implementation showcases modern distributed system patterns and provides a solid foundation for scalable, resilient applications.**
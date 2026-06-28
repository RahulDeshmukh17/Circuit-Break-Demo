# Order Service

`order-service` is a Spring Boot microservice that exposes an order placement endpoint and delegates user validation to a remote `user-service` using OpenFeign.

## Overview

- Runs on port `8081`
- Calls `user-service` at `http://localhost:8080`
- Uses Resilience4j circuit breaker to protect against user-service failures
- Returns a successful order placement message when the user service responds
- Returns `503 Service Unavailable` when the fallback is triggered

## Key Features

- Spring Boot 4.1.0
- Spring Cloud OpenFeign for HTTP client integration
- Resilience4j circuit breaker for remote service fault tolerance
- H2 console enabled for embedded database access
- JPA dependencies configured for future persistence support

## Requirements

- Java 17
- Maven wrapper included (`mvnw`, `mvnw.cmd`)
- Running `user-service` on `http://localhost:8080`

## Build and Run

From the `order-service` directory:

```powershell
./mvnw.cmd clean package
./mvnw.cmd spring-boot:run
```

Or run the packaged JAR:

```powershell
./mvnw.cmd package
java -jar target/order-service-0.0.1-SNAPSHOT.jar
```

## API

### Place Order

```
GET http://localhost:8081/placeOrder/{userId}
```

Response behavior:

- `200 OK` when the user is found and order placement succeeds.
- `503 Service Unavailable` when the user service is unavailable and the circuit breaker fallback executes.

### Example

```powershell
curl http://localhost:8081/placeOrder/1
```

Sample success response:

```
Order Placed Successfully for User : John
```

Sample fallback response:

```
User Service Temporarily Available. Please try again later
```

## Circuit Breaker

The circuit breaker is configured on the `UserService.getUserDetails(...)` call using the Resilience4j instance named `userServiceCB`.

Current settings in `src/main/resources/application.yaml`:

- sliding window size: `5`
- minimum number of calls: `5`
- failure rate threshold: `50%`
- wait duration in open state: `10s`
- permitted calls in half-open state: `2`
- automatic transition to half-open enabled

## Configuration

Important settings are located in `src/main/resources/application.yaml`:

- `server.port`: `8081`
- `spring.application.name`: `order-service`
- `resilience4j.circuitbreaker.instances.userServiceCB`
- `management.endpoints.web.exposure.include`: `health`

## Notes

- The Feign client is currently configured with a fixed `url` value for `user-service`.
- `user-service` must be available on `localhost:8080` for normal operation.
- The order service currently uses the returned user's first name in its success message.

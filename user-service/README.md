# User Service

`user-service` is a Spring Boot microservice that exposes simple user CRUD endpoints backed by an in-memory H2 database.

## Summary

- Runs on port `8080`
- Stores users in H2 memory at `jdbc:h2:mem:user_db`
- Provides HTTP endpoints to list, create, and retrieve users
- Used by `order-service` via Feign at `/users/{userId}`

## Endpoints

- `GET /users` — list all users
- `POST /users` — create a new user
- `GET /users/{userId}` — fetch user details by ID

## Build and Run

From `user-service`:

```powershell
./mvnw.cmd clean package
./mvnw.cmd spring-boot:run
```

Or:

```powershell
java -jar target/user-service-0.0.1-SNAPSHOT.jar
```

## Notes

- `application.yaml` enables the H2 console and actuator health endpoint.
- Java 21 is required by this module.

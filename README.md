# Alto - Java 21 Spring Boot project

A small REST API for creating and managing Alto rider bookings.

## Technology
- Java 21
- Spring Boot 3.4.2
- Spring Web
- Spring Data JPA
- Jakarta Bean Validation
- H2 in-memory database
- Maven

## Package structure

```text
com.ridesahre.alto
├── AltoApplication.java
├── controller
│   └── AltoRiderController.java
├── customer
│   ├── AltoRiders.java
│   └── AltoRiderEntity.java
├── repository
│   └── AltoRiderRepository.java
└── service
    ├── AltoRiderService.java
    └── AltoRiderServiceImpl.java
```

## Run

Make sure Java 21 and Maven are installed, then run:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/riders` | Create a rider booking |
| GET | `/api/riders` | Get all rider bookings |
| GET | `/api/riders/{id}` | Get one rider booking |
| DELETE | `/api/riders/{id}` | Delete a rider booking |

## Example request

```json
{
  "firstName": "John",
  "lastName": "Smith",
  "pickUpLocation": "Dallas Love Field Airport",
  "dropOffLocation": "Downtown Dallas",
  "pickUpTime": "2026-12-20T10:30:00",
  "dropOffTime": "2026-12-20T11:00:00"
}
```

The `AltoRiderService` is a Java 21 sealed interface. It explicitly permits
`AltoRiderServiceImpl`, which is declared `final`, satisfying Java's sealed
type rules.

Note: The requested package spelling `com.ridesahre.alto` is used exactly.
If `ridesahre` was a typo and you intended `com.rideshare.alto`, rename the
package and Maven group ID consistently.

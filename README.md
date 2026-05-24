# Screen Test Assignment

A Spring Boot 3.5.5 + Java 17 based assignment project implementing two REST API tasks with proper layered architecture, validation, exception handling, H2 database integration, testing, and a modern interactive preview dashboard.

---

## Tech Stack

- Java 17
- Spring Boot 3.5.5
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- JUnit 5
- Mockito
- MockMvc
- Lombok

---

## Features

### Task 1: Text Replacement API
Implements text transformation rules based on input length.

### Task 2: Forecast API
Fetches live weather data from Open-Meteo API, extracts maximum values, stores results in database, and returns structured responses.

### Additional Features
- Global exception handling
- Request validation
- H2 in-memory database
- Automated test cases
- Interactive modern UI dashboard for API preview
- Copy API response support
- Responsive frontend preview

---

# Project Structure

```text
src/
├── main/
│   ├── java/com/example/screen_test/
│   │   ├── config/
│   │   │   └── AppConfig.java
│   │   │
│   │   ├── controller/
│   │   │   ├── ForecastController.java
│   │   │   └── TextReplaceController.java
│   │   │
│   │   ├── dto/
│   │   │   ├── ForecastRequest.java
│   │   │   ├── ForecastResponse.java
│   │   │   ├── ErrorResponse.java
│   │   │   └── OpenMeteoResponse.java
│   │   │
│   │   ├── entity/
│   │   │   └── ForecastRecord.java
│   │   │
│   │   ├── exception/
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   └── UpstreamApiException.java
│   │   │
│   │   ├── repository/
│   │   │   └── ForecastRepository.java
│   │   │
│   │   ├── service/
│   │   │   ├── ForecastService.java
│   │   │   └── TextReplaceService.java
│   │   │
│   │   └── ScreenTestApplication.java
│   │
│   └── resources/
│       ├── application.properties
│       └── static/
│           └── index.html
│
└── test/
    └── java/com/example/screen_test/
        ├── controller/
        │   ├── ForecastControllerTest.java
        │   └── TextReplaceControllerTest.java
        │
        ├── service/
        │   └── ForecastServiceTest.java
        │
        ├── integration/
        │   └── ForecastIntegrationTest.java
        │
        └── ScreenTestApplicationTests.java
```

---

# Task 1: Text Replacement API

## Endpoint

```http
GET /api/v1/replace?text=value
```

## Rules

- If input length < 2 → 400 Bad Request
- If input length = 2 → 200 OK with empty response
- If input length > 2:
    - first character becomes `*`
    - last character becomes `$`

---

## Examples

### Request

```http
GET /api/v1/replace?text=elephant
```

Response:

```text
*lephan$
```

---

### Request

```http
GET /api/v1/replace?text=abc
```

Response:

```text
*b$
```

---

### Request

```http
GET /api/v1/replace?text=hi
```

Response:

```text
(empty body)
```

---

### Request

```http
GET /api/v1/replace?text=a
```

Response:

```json
{
  "timestamp": "...",
  "status": 400,
  "error": "Bad Request",
  "message": "Text must contain at least 2 characters",
  "path": "/api/v1/replace"
}
```

---

# Task 2: Forecast API

## Endpoint

```http
POST /api/v1/forcast
```

## Request Body

```json
{
  "addTemprature": true,
  "addHumidity": true,
  "addWindSpeed": true
}
```

---

## Functionality

This API:

- Calls external Open-Meteo weather API
- Fetches live weather forecast
- Extracts:
    - maximum temperature
    - maximum humidity
    - maximum wind speed
- Stores extracted values in H2 database
- Returns structured API response

---

## External API Used

```text
https://api.open-meteo.com/v1/forecast
```

---

## Success Response

```json
{
  "maxTemperature": 31.7,
  "maxHumidity": 89.0,
  "maxWindSpeed": 15.6,
  "message": "Forecast saved successfully"
}
```

---

## Error Responses

### Missing Request Fields

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "All request body parameters are mandatory"
}
```

---

### Upstream API Failure

```json
{
  "status": 502,
  "error": "Upstream API Unreachable",
  "message": "Connection to the upstream is unreachable"
}
```

---

### Internal Server Error

```json
{
  "status": 500,
  "error": "Internal Server Error",
  "message": "Something went wrong"
}
```

---

# H2 Database

## Console

Open:

```text
http://localhost:8080/h2-console
```

Credentials:

```text
JDBC URL: jdbc:h2:mem:forecastdb
Username: sa
Password: (leave empty)
```

Run query:

```sql
SELECT * FROM FORECAST_RECORDS;
```

---

# Interactive Dashboard Preview

A modern UI dashboard is included for testing both APIs directly from browser.

Open:

```text
http://localhost:8080
```

Features:

- Task 1 live testing
- Task 2 live testing
- response viewer
- loading indicators
- copy response button
- responsive modern UI

---

# Running the Project

## Clone

```bash
git clone <your-repo-url>
cd screen-test
```

---

## Build

```bash
mvn clean install
```

---

## Run

```bash
mvn spring-boot:run
```

---

# Run Tests

```bash
mvn test
```

---

# Test Coverage

Includes:

- Controller tests
- Service tests
- Integration tests
- Validation scenarios
- Positive test cases
- Negative test cases
- Edge cases

---

# Author

Sarthak Singh
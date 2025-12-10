# Crewmeister FX Service
### Spring Boot Microservice for Foreign Exchange Rates

A lightweight Spring Boot microservice developed for the Crewmeister coding challenge.  
It fetches foreign exchange rates from the German Central Bank (Bundesbank) and provides conversion functionality via REST APIs.

---

## Features

- **Automated Import:** Fetches daily rates (USD, GBP, CHF, JPY) on startup
- **H2 In-Memory DB:** Fast and self-contained
- **Financial Accuracy:** Fully `BigDecimal`-based calculations
- **Interactive Docs:** Swagger UI integration
- **Graceful Errors:** Clean `404` for missing dates (weekends/holidays)

---

## Tech Stack

| Technology | Purpose |
|-----------|---------|
| **Java 11** | Language |
| **Spring Boot 2.x** | Web, Data JPA |
| **H2 Database** | In-memory storage |
| **Lombok** | Code reduction |
| **SpringDoc OpenAPI** | Swagger UI |
| **JUnit 5 / Mockito** | Testing |

---

# 🚀 Getting Started

## Prerequisites
- Java 11
- Maven 3.x

---

## Clone the repository
```bash
git clone <repo-url>
cd crewmeister-challenge
```

## Build the project
```bash
mvn clean install
```

## Run the application
```bash
mvn spring-boot:run
```

## Expected startup message
```
--- Import Completed. Total Rates: [Count] ---
```

---

# API Documentation

Swagger UI available at:

**http://localhost:8080/swagger-ui/index.html**

---

# API Endpoints

## 1. List Available Currencies
**GET** `/api/currencies`

Example response:
```json
["CHF", "GBP", "JPY", "USD"]
```

---

## 2. Get Rates for a Specific Date
**GET** `/api/rates/{date}`  
Format: `YYYY-MM-DD`

Example:
```
/api/rates/2023-11-15
```

---

## 3. Convert Currency
**GET** `/api/convert`

### Query Parameters

| Parameter | Description | Example |
|----------|-------------|---------|
| amount | Amount to convert | `100.00` |
| currency | Currency code | `USD` |
| date | Conversion date | `2023-11-15` |

Example request:
```
http://localhost:8080/api/convert?amount=100&currency=USD&date=2023-11-15
```

---

## 4. Get All Historical Rates
**GET** `/api/rates`

---

# Design Decisions

### Data Source
Bundesbank BBEX3 CSV series chosen for high reliability.

### Precision
Strict use of `BigDecimal` — no floating-point errors.

### Architecture
Follows **Controller → Service → Repository** pattern.

### Error Handling
Missing rates (e.g., weekends) return structured **HTTP 404** responses.

---

# Testing

Run all unit tests:
```bash
mvn test
```

Tests cover:

- Conversion logic
- Missing date handling
- Rate lookups  

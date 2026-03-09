# report-api

Reactive microservice that stores bootcamp report snapshots and exposes metrics queries.

## User Stories Covered

### HU8 - Register bootcamp report

As an admin
I need to register bootcamp reports
So I can build metrics about user behavior and bootcamp performance.

Rules implemented:

1. Every bootcamp registration can be persisted as a report snapshot.
2. Stored report includes bootcamp data, capability count, technology count, and enrolled participant count.
3. Endpoint is designed for asynchronous integration from `bootcamp-api` (returning `202 Accepted`).

### HU9 - Show bootcamp with highest person count

As an admin
I need to list the bootcamp with the highest number of participants
So I can identify the most successful bootcamp.

Rules implemented:

1. Returns full report data of top bootcamp.
2. Includes participants (name and email), capabilities, and technologies.

## Why MongoDB Here

MongoDB is used in `report-api` as a denormalized read-model store:

- HU8 persists full bootcamp snapshots in one document.
- HU9 reads and sorts quickly by `participantCount`.
- This avoids heavy joins across multiple microservices at query time.

## Stack

- Java 21
- Spring Boot 3.4.3
- Spring WebFlux
- Spring Data Reactive MongoDB
- OpenAPI / Swagger
- JUnit 5 + Reactor Test + Mockito

## Endpoints

### HU8 - Register report

- Method: `POST`
- Path: `/api/v1/reports/bootcamps`
- Success HTTP: `202 Accepted`

Example request:

```json
{
  "bootcampId": 10,
  "bootcampName": "Backend Java Bootcamp",
  "launchDate": "2026-04-01",
  "durationWeeks": 8,
  "participants": [
    { "id": 101, "name": "Andrea Garcia", "email": "andrea@onclass.com" }
  ],
  "capabilities": [
    {
      "id": 2,
      "name": "Backend Developer",
      "technologies": [
        { "id": 11, "name": "Java" },
        { "id": 12, "name": "Spring Boot" }
      ]
    }
  ]
}
```

### HU9 - Top bootcamp by persons

- Method: `GET`
- Path: `/api/v1/reports/bootcamps/top-by-persons`
- Success HTTP: `200 OK`

## Environment Variables

- `MONGODB_URI` (default: `mongodb://localhost:27017/report_db`)

## Run Local

```powershell
.\gradlew.bat bootRun
```

Service URL: `http://localhost:8084`

## API Docs

- Swagger UI: `http://localhost:8084/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8084/v3/api-docs`

## Tests

```powershell
.\gradlew.bat test
```

# 🚌 transport-api

REST API for a city transport service: manage bus routes and view commuters. Includes a small web page that works with the API.

## Tech stack

Java 25 · Spring Boot 4 (Web MVC) · JDBC · PostgreSQL · Maven · HTML/CSS/JavaScript

## API

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/buses` | List all buses |
| `POST` | `/buses` | Add a bus |
| `DELETE` | `/buses/{routeNumber}` | Delete a bus by route number |
| `GET` | `/commuters` | List all commuters |

Example:

```bash
curl -X POST http://localhost:8080/buses \
  -H "Content-Type: application/json" \
  -d '{"routeNumber": 10, "capacity": 50}'

curl http://localhost:8080/buses
# [{"capacity":50,"routeNumber":10}]
```

## How to run

You need JDK 25 and PostgreSQL.

**1. Create the database**

```sql
CREATE DATABASE transport;
```

Connect to `transport` and create the tables:

```sql
CREATE TABLE bus (
    route_number INT PRIMARY KEY,
    capacity     INT NOT NULL
);

CREATE TABLE commuter (
    id             SERIAL PRIMARY KEY,
    name           VARCHAR(100) NOT NULL,
    ticket_balance NUMERIC(10, 2) NOT NULL DEFAULT 0
);
```

**2. Set the password** of the `postgres` user in the `DB_PASSWORD` environment variable

```bash
# Linux / macOS
export DB_PASSWORD=your_password

# Windows PowerShell
$env:DB_PASSWORD="your_password"
```

**3. Start the app**

```bash
./mvnw spring-boot:run      # Windows: .\mvnw.cmd spring-boot:run
```

Open http://localhost:8080.

## Structure

- `BusController`, `CommuterController`: REST endpoints
- `BusRepository`, `BusDAO`, `CommuterDAO`: database access with JDBC
- `Transport`, `Bus`, `Commuter`: domain model
- `resources/static`: web page

## Author

Nurasyl Raiskaliev · [github.com/vuus1d](https://github.com/vuus1d)

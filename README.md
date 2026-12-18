# Hospital Management System

A full-stack hospital management application built with **Java 17, Spring Boot 3, Spring Data JPA/Hibernate and MySQL**, with a lightweight HTML/CSS/JavaScript dashboard. It manages patient records, doctor profiles and appointment scheduling through clean layered architecture and REST APIs — and it can be demoed in under a minute with Docker or a zero-setup H2 dev profile.

## Features

- **Patient management** — create, view, update and delete patient records (name, age, gender, phone, address, medical history) with bean validation.
- **Doctor management** — doctor profiles with specialization, contact details and available days.
- **Appointment scheduling** — book appointments linking patients to doctors with date, time, reason and status tracking (`SCHEDULED`, `COMPLETED`, `CANCELLED`); query appointments by patient or by doctor.
- **REST API** — full CRUD endpoints for all three modules, proper HTTP status codes (201 on create, 204 on delete, 404 when missing).
- **Web dashboard** — responsive HTML/CSS/vanilla-JS frontend served by Spring Boot, using fetch-based API calls with no page reloads.
- **Zero-setup demo mode** — H2 in-memory dev profile with realistic seeded doctors, patients and appointments.
- **Docker support** — one-command MySQL + app stack via Docker Compose with a database healthcheck.
- **Integration tests** — Spring Boot + MockMvc tests on H2 covering patient creation and appointment booking.

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Backend | Spring Boot 3.3, Spring Web, Spring Data JPA, Hibernate, Bean Validation |
| Database | MySQL 8 (default profile), H2 in-memory (dev profile and tests) |
| Frontend | HTML5, CSS3, Vanilla JavaScript (fetch API) |
| Build | Maven |
| Deployment | Docker, Docker Compose |
| Testing | JUnit 5, Spring Boot Test, MockMvc, AssertJ |

## Architecture

```
Browser (HTML/CSS/JS dashboard)
        │  fetch / JSON
        ▼
REST Controllers  ──►  Service layer  ──►  Spring Data JPA Repositories
(Patient, Doctor,        (business            │
 Appointment)             rules)              ▼
                                        Hibernate ORM
                                              │
                                     MySQL 8  /  H2 (dev)
```

The backend follows a conventional layered design: controllers handle HTTP, services hold business rules (for example, defaulting new appointments to `SCHEDULED`), and repositories provide data access through Spring Data JPA.

## Quick Start

### Option 1 — Docker Compose (recommended)

Prerequisites: Docker with the Compose plugin.

```bash
git clone https://github.com/bandar-ghousemoddin/hospital-management-system.git
cd hospital-management-system
docker compose up --build
```

Open **http://localhost:8080**. MySQL runs in its own container with a healthcheck; the app starts once the database is ready. Stop with `docker compose down` (add `-v` to also delete the database volume). Set `MYSQL_ROOT_PASSWORD` in a `.env` file to change the database password (see `.env.example`).

### Option 2 — Zero setup, no MySQL (dev profile)

Prerequisites: JDK 17+ and Maven.

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

This runs on an in-memory H2 database and seeds sample doctors, patients and appointments, so the dashboard has data immediately. The H2 console is available at http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:hospital_db`, user `sa`, empty password). Data resets when the app stops.

### Option 3 — Local MySQL

Prerequisites: JDK 17+, Maven and MySQL 8.

```bash
export DB_URL="jdbc:mysql://localhost:3306/hospital_management_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC"
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
mvn spring-boot:run
```

The database and tables are created automatically on first run. Configuration is read from environment variables with local defaults — see `.env.example` and `src/main/resources/application.properties`.

## REST API

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/patients` | List all patients |
| GET | `/api/patients/{id}` | Get patient by ID |
| POST | `/api/patients` | Create a patient |
| PUT | `/api/patients/{id}` | Update a patient |
| DELETE | `/api/patients/{id}` | Delete a patient |
| GET | `/api/doctors` | List all doctors |
| GET | `/api/doctors/{id}` | Get doctor by ID |
| POST | `/api/doctors` | Create a doctor |
| PUT | `/api/doctors/{id}` | Update a doctor |
| DELETE | `/api/doctors/{id}` | Delete a doctor |
| GET | `/api/appointments` | List all appointments |
| GET | `/api/appointments/{id}` | Get appointment by ID |
| GET | `/api/appointments/doctor/{doctorId}` | Appointments for a doctor |
| GET | `/api/appointments/patient/{patientId}` | Appointments for a patient |
| POST | `/api/appointments` | Book an appointment |
| PUT | `/api/appointments/{id}` | Update an appointment |
| DELETE | `/api/appointments/{id}` | Cancel/delete an appointment |

### Sample requests

```bash
# Create a patient
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{"name":"Arjun Patel","age":34,"gender":"Male","phoneNumber":"+91-90080-12345","address":"HSR Layout, Bengaluru","medicalHistory":"Hypertension"}'

# Create a doctor
curl -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{"name":"Dr. Ananya Sharma","specialization":"Cardiology","phoneNumber":"+91-98450-11223","email":"ananya.sharma@citycare.example","availableDays":"Mon-Fri"}'

# Book an appointment (use the IDs returned above)
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{"patient":{"id":1},"doctor":{"id":1},"appointmentDate":"2026-12-22","appointmentTime":"10:30:00","reason":"Routine cardiology review"}'

# List a patient's appointments
curl http://localhost:8080/api/appointments/patient/1
```

## Tests

```bash
mvn test
```

Integration tests run against an in-memory H2 database (no MySQL needed) and cover patient creation/retrieval and end-to-end appointment booking.

## Project Structure

```
hospital-management-system/
├── Dockerfile
├── docker-compose.yml
├── .env.example
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/hms/hospitalmanagement/
    │   │   ├── config/          # Dev-profile sample data seeder
    │   │   ├── controller/      # REST controllers
    │   │   ├── model/           # JPA entities (Patient, Doctor, Appointment)
    │   │   ├── repository/      # Spring Data JPA repositories
    │   │   ├── service/         # Business logic layer
    │   │   └── HospitalManagementApplication.java
    │   └── resources/
    │       ├── static/          # Frontend dashboard (index.html, style.css, app.js)
    │       ├── application.properties        # MySQL (default profile)
    │       └── application-dev.properties    # H2 demo profile
    └── test/
        ├── java/com/hms/hospitalmanagement/   # MockMvc integration tests
        └── resources/application-test.properties
```

## Author

**Ghousemoddin Bandar** — Java Full Stack Developer (Spring Boot, React, REST APIs, SQL), Bengaluru.
GitHub: https://github.com/bandar-ghousemoddin

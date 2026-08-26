# Hospital Management System

A web-based Hospital Management System built with **Java, Spring Boot, and MySQL** for managing patient records, doctor details, and appointments.

## Features
- **Patient Management** – Add, view, update, and delete patient records (name, age, gender, contact, medical history).
- **Doctor Management** – Add, view, update, and delete doctor profiles (specialization, contact, availability).
- **Appointment Scheduling** – Book, view, and cancel appointments linking patients to doctors with date/time and status tracking.
- **REST API** – Full CRUD REST endpoints for all three modules.
- **Simple Web UI** – HTML/CSS/JavaScript frontend that consumes the REST APIs (no page reloads, fetch-based).

## Tech Stack
- **Backend:** Java 17, Spring Boot 3, Spring Data JPA, Hibernate
- **Database:** MySQL
- **Frontend:** HTML5, CSS3, Vanilla JavaScript
- **Build Tool:** Maven

## Project Structure
```
hospital-management-system/
├── src/main/java/com/hms/hospitalmanagement/
│   ├── controller/       # REST controllers (Patient, Doctor, Appointment)
│   ├── model/            # JPA entities
│   ├── repository/       # Spring Data JPA repositories
│   ├── service/          # Business logic layer
│   └── HospitalManagementApplication.java
├── src/main/resources/
│   ├── static/           # Frontend (index.html, style.css, app.js)
│   └── application.properties
└── pom.xml
```

## Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8+

### 1. Configure the Database
Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_management_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```
The database and tables are created automatically on first run (`spring.jpa.hibernate.ddl-auto=update`).

### 2. Run the Application
```bash
mvn spring-boot:run
```
The app starts at **http://localhost:8080**

### 3. Use the App
Open **http://localhost:8080** in your browser to use the Patients / Doctors / Appointments dashboard.

## REST API Endpoints

| Method | Endpoint                          | Description                |
|--------|------------------------------------|-----------------------------|
| GET    | /api/patients                     | List all patients          |
| GET    | /api/patients/{id}                | Get patient by ID          |
| POST   | /api/patients                     | Create a new patient       |
| PUT    | /api/patients/{id}                | Update a patient           |
| DELETE | /api/patients/{id}                | Delete a patient           |
| GET    | /api/doctors                      | List all doctors           |
| POST   | /api/doctors                      | Create a new doctor        |
| PUT    | /api/doctors/{id}                 | Update a doctor            |
| DELETE | /api/doctors/{id}                 | Delete a doctor            |
| GET    | /api/appointments                 | List all appointments      |
| GET    | /api/appointments/doctor/{id}     | Appointments for a doctor  |
| GET    | /api/appointments/patient/{id}    | Appointments for a patient |
| POST   | /api/appointments                 | Book a new appointment     |
| DELETE | /api/appointments/{id}            | Cancel an appointment      |

## Author
Ghousemoddin Bandar

# CareConnect – Healthcare Appointment Management API

CareConnect is a RESTful healthcare appointment management backend built with Java and Spring Boot. The application provides APIs for managing patients, doctors, and medical appointments while storing data persistently in PostgreSQL.

This project demonstrates backend development concepts including REST API design, layered architecture, relational database integration, entity relationships, validation, exception handling, and API testing.

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman
- Eclipse IDE

## Features

- Create and retrieve patients
- Create, retrieve, update, and delete doctors
- Create, retrieve, and delete appointments
- Associate appointments with existing patients and doctors
- Retrieve appointments by patient
- Retrieve appointments by doctor
- Input validation
- Global exception handling
- PostgreSQL database persistence
- RESTful HTTP status codes
- Environment-variable-based database credentials

## Architecture

The application follows a layered backend architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
PostgreSQL Database
```

### Main Entities

**Patient**
- ID
- First name
- Last name
- Date of birth
- Email
- Phone number

**Doctor**
- ID
- Name
- Specialty
- Email
- Phone number

**Appointment**
- ID
- Patient
- Doctor
- Appointment date
- Appointment time
- Reason for visit
- Status

Appointments are associated with both a patient and a doctor through relational database relationships.

## API Endpoints

### Patients

| Method | Endpoint | Description |
|---|---|---|
| POST | `/patients` | Create a patient |
| GET | `/patients` | Retrieve all patients |

### Doctors

| Method | Endpoint | Description |
|---|---|---|
| POST | `/doctors` | Create a doctor |
| GET | `/doctors` | Retrieve all doctors |
| GET | `/doctors/{id}` | Retrieve a doctor by ID |
| PUT | `/doctors/{id}` | Update a doctor |
| DELETE | `/doctors/{id}` | Delete a doctor |

### Appointments

| Method | Endpoint | Description |
|---|---|---|
| POST | `/appointments` | Create an appointment |
| GET | `/appointments/{id}` | Retrieve an appointment by ID |
| GET | `/appointments/patient/{patientId}` | Retrieve appointments for a patient |
| GET | `/appointments/doctor/{doctorId}` | Retrieve appointments for a doctor |
| DELETE | `/appointments/{id}` | Delete an appointment |

## Example Appointment Request

```json
{
  "patient": {
    "id": 1
  },
  "doctor": {
    "id": 1
  },
  "appointmentDate": "2026-08-20",
  "appointmentTime": "10:30:00",
  "reasonForVisit": "Cardiology follow-up",
  "status": "SCHEDULED"
}
```

## Database

CareConnect uses PostgreSQL for persistent storage.

The primary database entities are:

```text
Patient ───< Appointment >─── Doctor
```

Each appointment references an existing patient and doctor.

## Configuration

Database credentials are provided through environment variables rather than being stored directly in the source code.

Example configuration:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/careconnect}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}
```

Set `DB_PASSWORD` in your local environment before running the application.

## Running the Application

1. Install Java 21 and PostgreSQL.
2. Create a PostgreSQL database named `careconnect`.
3. Configure the `DB_PASSWORD` environment variable.
4. Clone the repository.
5. Navigate to the project directory.
6. Start the application using Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API runs locally at:

```text
http://localhost:8081
```

## API Testing

The REST endpoints were manually tested using Postman, including successful creation, retrieval, update, deletion, entity relationships, and HTTP response handling.

Example successful responses include:

- `200 OK` – successful retrieval/update
- `201 Created` – successful resource creation
- `204 No Content` – successful deletion
- `400 Bad Request` – invalid request data

## What This Project Demonstrates

This project demonstrates practical experience with:

- Object-oriented Java development
- Spring Boot REST API development
- Controller-Service-Repository architecture
- Spring Data JPA and Hibernate
- PostgreSQL integration
- Relational data modeling
- HTTP methods and status codes
- JSON request/response handling
- Input validation and exception handling
- API testing and debugging
- Secure configuration using environment variables
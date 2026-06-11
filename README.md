# Employee CRUD API

A RESTful API for managing employee records built with Spring Boot.

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Validation
- PostgreSQL

## Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create a new employee |
| PUT | `/employees/{id}` | Update an employee |
| DELETE | `/employees/{id}` | Delete an employee |

## Employee Fields

| Field | Validation |
|-------|------------|
| name | Required |
| department | Required |
| salary | Required, must be positive |

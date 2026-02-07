# Movie API - Java Spring Boot REST Task

This is a simple Java Spring Boot backend application that implements a RESTful API for managing a collection of movies (items).  
It uses an in-memory data store (ArrayList) to store and manage movies.

---

## Tech Stack
- Java 17
- Spring Boot
- Spring Web
- Bean Validation (Jakarta Validation)

---

## How to Run the Application (Local)

### Prerequisites
- Java 17 installed
- Maven installed (optional if using IDE)

### Steps
1. Download / clone the project
2. Open the project in IntelliJ / Eclipse / VS Code
3. Run the main class:

`MovieApiApplication.java`

The server will start on:
http://localhost:8080

---

## API Endpoints

### 1) Add a New Movie
**POST** `/api/movies`

#### Request Body (JSON)
```json
{
  "title": "Interstellar",
  "description": "Sci-fi movie about space and time.",
  "genre": "Sci-Fi",
  "rating": 9.2
}
{
  "id": 1,
  "title": "Interstellar",
  "description": "Sci-fi movie about space and time.",
  "genre": "Sci-Fi",
  "rating": 9.2
}

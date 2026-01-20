# Library API Demo

This project is a Spring Boot RESTful API for managing a library system, including books, authors, and genres. It demonstrates a clean architecture using controllers, services, repositories, DTOs, and JPA entities.

## Features
- Manage books, authors, and genres with full CRUD operations
- Data Transfer Objects (DTOs) for safe API exposure
- Relational mapping with JPA/Hibernate
- OpenAPI/Swagger documentation
- CORS configuration for frontend integration

## Technologies
- Java 17+
- Spring Boot
- Spring Data JPA
- H2 (or any compatible database)
- Maven
- Swagger/OpenAPI (springdoc)

## Getting Started

### Prerequisites
- Java 17 or newer
- Maven

### Build & Run
1. Clone the repository:
   ```sh
   git clone <your-repo-url>
   cd demo
   ```
2. Build the project:
   ```sh
   mvn clean install
   ```
3. Run the application:
   ```sh
   mvn spring-boot:run
   ```
   The API will be available at `http://localhost:8080`.

## API Endpoints
See [endpoints.txt](endpoints.txt) for a full list of available endpoints and their usage.

- Books: `/api/books`
- Authors: `/api/authors`
- Genres: `/api/genres`

## API Documentation
- OpenAPI JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)
- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## License
This project is for educational/demo purposes.

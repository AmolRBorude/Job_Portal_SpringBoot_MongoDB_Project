# Job Project Mongo

A simple Job Posting board REST API built with **Spring Boot** and **MongoDB**.

## Features
- Add a new job post
- View all job posts
- Search job posts by keyword (matches profile, description, and tech stack)

## Tech Stack
- Java 17+
- Spring Boot
- Spring Data MongoDB
- Maven

## Project Structure
```
Job_Project_Mongo/
├── src/main/java/com/mongodblearn/example/
│   ├── model/           -> Post entity
│   ├── repository/      -> PostRepository, SearchRepository (+ Impl)
│   ├── controller/       -> PostController (REST endpoints)
│   └── JobProjectMongoApplication.java
└── src/main/resources/
    └── application.properties
```

## Prerequisites
- Java 17 or higher
- Maven (or use the included `mvnw` wrapper)
- A MongoDB instance — either:
  - a local MongoDB server running on `localhost:27017`, or
  - a MongoDB Atlas cluster (cloud)

## Setup

1. Clone the repository
   ```bash
   git clone <your-repo-url>
   cd Job_Project_Mongo
   ```

2. Configure your database connection in `src/main/resources/application.properties`:

   **Local MongoDB:**
   ```properties
   spring.data.mongodb.host=localhost
   spring.data.mongodb.port=27017
   spring.data.mongodb.database=jobportal
   ```

   **MongoDB Atlas:**
   ```properties
   spring.data.mongodb.uri=<your-atlas-connection-string>
   spring.data.mongodb.database=<your-database-name>
   ```

3. Run the application
   ```bash
   ./mvnw spring-boot:run
   ```
   or import into your IDE (Eclipse/IntelliJ) and run `JobProjectMongoApplication.java`.

4. The API will be available at `http://localhost:8080`

## API Endpoints

| Method | Endpoint          | Description                                  |
|--------|-------------------|-----------------------------------------------|
| GET    | `/allPosts`       | Get all job posts                             |
| POST   | `/post`           | Add a new job post                            |
| GET    | `/posts/{text}`   | Search job posts by keyword (top 5 results)   |

### Sample Request Body (`POST /post`)
```json
{
  "profile": "Java Developer",
  "desc": "Backend development using Java and Spring Boot",
  "exp": 2,
  "techs": ["Java", "Spring Boot", "MongoDB"]
}
```

## Notes
- Search is implemented using a case-insensitive regex query across `profile`, `desc`, and `techs` — no Atlas Search index required, so it works on any local or cloud MongoDB deployment.
- Results are limited to the top 5 matches, sorted by experience.

## License
This project is for educational purposes.


# LinkSnap

A URL shortening REST API built with Java and Spring Boot.

LinkSnap allows users to convert long URLs into short, shareable links, track clicks, and view link analytics.

## Features

- Create shortened URLs.
- Generate unique 8-character short codes.
- Create custom short codes.
- Prevent duplicate custom codes.
- Redirect users to original URLs.
- Track link clicks.
- Retrieve link statistics.
- Delete shortened URLs.
- Paginated link listing.
- Validate incoming URLs.
- Centralized exception handling.
- Unit and controller tests.

## Tech Stack

- Java 26
- Spring Boot 4.2.1
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- JUnit 5
- Mockito
- MockMvc

## Getting Started

### Prerequisites

- Java 26 or compatible configured JDK
- Maven
- PostgreSQL

### 1. Clone the repository

```bash
git clone https://github.com/anuroopj/linksnap.git
cd linksnap
```

### 2. Create the PostgreSQL database

```sql
CREATE DATABASE linksnap_db;
```

### 3. Configure application.properties

Open:

`src/main/resources/application.properties`

Configure your PostgreSQL credentials:

```properties
spring.application.name=linksnap

spring.datasource.url=jdbc:postgresql://localhost:5432/linksnap_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_POSTGRES_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

### 4. Run the application

Using Maven:

```bash
./mvnw spring-boot:run
```

The API will run at:

`http://localhost:8080`

## API Documentation

### Create a shortened URL

**POST** `/api/links`

Request:

```json
{
  "url": "https://www.google.com"
}
```

Response:

```json
{
  "id": 1,
  "urlOriginal": "https://www.google.com",
  "shortCode": "436e0a06",
  "clickCount": 0,
  "createdAt": "2027-01-01T22:54:05"
}
```

### Create a custom short URL

**POST** `/api/links`

Request:

```json
{
  "url": "https://www.google.com",
  "customCode": "google"
}
```

Resulting short URL:

`http://localhost:8080/google`

Custom codes must contain 3–20 letters or numbers.

### Redirect to the original URL

**GET** `/{shortCode}`

Example:

```http
GET /google
```

Returns HTTP `302 Found` and redirects to the original URL.

Each successful redirect increments the click count.

### Retrieve link statistics

**GET** `/api/links/{shortCode}/stats`

Example:

```http
GET /api/links/google/stats
```

Response:

```json
{
  "urlOriginal": "https://www.google.com",
  "shortCode": "google",
  "clickCount": 5,
  "createdAt": "2027-01-01T22:54:05"
}
```

### Retrieve all shortened links

**GET** `/api/links`

Supports pagination.

Example:

```http
GET /api/links?page=0&size=10
```

### Delete a shortened URL

**DELETE** `/api/links/{shortCode}`

Example:

```http
DELETE /api/links/google
```

Returns HTTP `204 No Content` when successful.

### Admin test endpoint

**GET** `/admin`

Returns:

```text
Admin page
```

## Error Handling

| HTTP Status | Description |
|---|---|
| 400 | Invalid request or URL |
| 404 | Short link not found |
| 409 | Custom short code already exists |
| 500 | Unexpected server error |

## Running Tests

Run all tests using Maven:

```bash
./mvnw test
```

The project includes service unit tests and controller tests using JUnit 5, Mockito, and MockMvc.

## Project Structure

```text
src
├── main
│   ├── java/com/linksnap/linksnap
│   │   ├── controller
│   │   ├── dto
│   │   ├── entity
│   │   ├── exception
│   │   ├── mapper
│   │   ├── repository
│   │   └── service
│   └── resources
│       └── application.properties
└── test
    └── java/com/linksnap/linksnap
        ├── controller
        └── service
```

## Author

Anuroop Jayan

GitHub: https://github.com/anuroopj

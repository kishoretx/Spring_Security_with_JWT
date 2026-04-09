# Spring Security with JWT

A demonstration Spring Boot 3 application securing REST APIs using **Spring Security 6** and **JWT (JSON Web Tokens)**.

---

## Features

- 🔐 **JWT Authentication** — stateless token-based auth using `jjwt` library
- 🚪 **Role-free Security** — endpoints are open or secured based on HTTP method:
  - `GET /api/products/**` — **public** (no auth required)
  - `POST /api/products` — **requires valid JWT**
  - `PUT /api/products/{id}` — **requires valid JWT**
  - `DELETE /api/products/{id}` — **requires valid JWT**
- 📋 **User Registration & Login** — `POST /api/auth/register`, `POST /api/auth/login`
- 📖 **OpenAPI 3 Documentation** — auto-generated via SpringDoc at `/swagger-ui.html`
- 🗄️ **H2 In-Memory Database** — pre-loaded with demo users and products (no setup needed)
- 🐳 **Docker & Docker Compose** ready
- ✅ **JUnit Integration Tests** — verify security rules and auth flow

---

## Tech Stack

| Component       | Library                          |
|-----------------|----------------------------------|
| Framework       | Spring Boot 3.4.4                |
| Security        | Spring Security 6                |
| JWT             | jjwt 0.12.6                      |
| Database        | Spring Data JPA + H2 (in-memory) |
| API Docs        | SpringDoc OpenAPI 2.8.4          |
| Java Version    | 21                               |

---

## Project Structure

```
src/main/java/com/demo/security/
├── SpringSecurityJwtApplication.java   # Main entry point
├── config/
│   ├── DataInitializer.java            # Seeds demo users + products
│   ├── OpenApiConfig.java               # Swagger/OpenAPI config
│   └── SecurityConfig.java             # Security rules + filter chain
├── controller/
│   ├── AuthController.java             # /api/auth/register, /api/auth/login
│   └── ProductController.java         # /api/products CRUD
├── dto/                                # Request/response records
├── entity/
│   ├── Product.java
│   └── User.java
├── exception/
│   └── GlobalExceptionHandler.java      # Centralized error handling
├── filter/
│   └── JwtAuthenticationFilter.java     # Intercepts every request for JWT
├── repository/
│   ├── ProductRepository.java
│   └── UserRepository.java
├── security/
│   ├── CustomUserDetailsService.java    # Loads user for Spring Security
│   └── JwtTokenProvider.java           # JWT generate/validate helpers
└── service/
    ├── AuthService.java
    └── ProductService.java
```

---

## API Endpoints

### Authentication

| Method | Path             | Auth | Description              |
|--------|------------------|------|--------------------------|
| POST   | `/api/auth/register` | ❌   | Register & get JWT      |
| POST   | `/api/auth/login`    | ❌   | Login & get JWT          |

### Products

| Method | Path                    | Auth | Description              |
|--------|-------------------------|------|--------------------------|
| GET    | `/api/products`         | ❌   | List all products        |
| GET    | `/api/products/{id}`     | ❌   | Get product by ID        |
| POST   | `/api/products`          | ✅   | Create a product         |
| PUT    | `/api/products/{id}`     | ✅   | Update a product         |
| DELETE | `/api/products/{id}`     | ✅   | Delete a product         |

---

## Quick Start

### Prerequisites

- **Java 21** (or 17+)
- **Maven 3.8+**

### Run Without Docker

```bash
# Clone or navigate to the project
cd Spring_Security_with_JWT

# Build & run
mvn spring-boot:run

# In another terminal — try the public endpoint
curl http://localhost:8080/api/products

# Register a new user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"alice","password":"secret123","email":"alice@demo.com"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"alice","password":"secret123"}'

# Create a product (replace <TOKEN> with the JWT from login)
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{"name":"Widget","description":"A demo widget","price":19.99,"quantity":100}'
```

### Run With Docker

```bash
cd Spring_Security_with_JWT/docker

# Build and start the container
docker-compose up --build

# App available at http://localhost:8080
```

### Run Tests

```bash
cd Spring_Security_with_JWT
mvn test
```

---
## H2 Database Console

Access the H2 console at:

```
http://localhost:8080/h2-console
```

## API Documentation

Interactive Swagger UI available at:

```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON spec:

```
http://localhost:8080/api-docs
```

---

## Demo Credentials

Two users are pre-seeded on startup:

| Username  | Password   | Email           |
|-----------|------------|-----------------|
| admin     | admin123   | admin@demo.com  |
| testuser  | test123    | test@demo.com   |

---

## Customizing the JWT Secret

The JWT secret is set in `application.yml` under `jwt.secret`. For production, override it with an environment variable:

```yaml
jwt:
  secret: ${JWT_SECRET}   # must be a long random string (256+ bits)
```

Or set it in `docker-compose.yml` or your deployment platform.

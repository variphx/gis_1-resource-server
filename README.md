# Product Resource Server

A Spring Boot resource server project that provides secured product APIs using OAuth2 and JWT.  
Built with **Java 21** and Spring Boot.

---

## 🚀 Prerequisites

- [Java JDK 21](https://adoptium.net/) installed and available on your system

```bash
java -version
```

should show `21`.

- No need to install Maven globally, this project already includes the **Maven Wrapper** (`mvnw`).

---

## ▶️ Running the Application

### 1. Clone the repository

```bash
git clone https://github.com/variphx/gis_1-resource-server.git
cd gis_1-resource-server
```

### 2. Run with Maven Wrapper

On Linux / macOS:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw spring-boot:run
```

This will start the server at:

```text
http://localhost:8080
```

---

## 🛠️ Building the Project

### Package the JAR

```bash
./mvnw clean package
```

The compiled JAR will be available under:

```text
target/resource-server-0.0.1-SNAPSHOT.jar
```

### Run the JAR

```bash
java -jar target/resource-server-0.0.1-SNAPSHOT.jar
```

---

## 🔐 Security

- This project is configured as an **OAuth2 Resource Server**.
- API endpoints require a **Bearer token (JWT)** issued by the Authorization Server (`http://localhost:9000`).

Example request:

```bash
curl -H "Authorization: Bearer <your-access-token>" http://localhost:8080/api/products
```

---

## 📖 API Documentation

The OpenAPI 3 specification is served as a static file at:

```text
http://localhost:8080/api-docs.yml
```

You can load this file into [Swagger Editor](https://editor.swagger.io/) or any OpenAPI viewer to explore the endpoints.

---

## 🧹 Clean & Rebuild

```bash
./mvnw clean install
```

---

## 📦 Dependencies

- Spring Boot 3.x
- Spring Security (OAuth2 Resource Server)
- Lombok
- H2 Database (in-memory, dev only)

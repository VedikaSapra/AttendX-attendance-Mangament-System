# AttendX – Attendance Management System

AttendX is a **Java Spring Boot–based Attendance Management System** designed as a clean, beginner‑friendly yet professional project that demonstrates **Java, Maven, REST APIs, Docker, and database integration**.

This project is ideal for:

* Java developers learning **Spring Boot**
* Beginners in **Docker & DevOps**
* College projects & interview demonstrations
* Portfolio / LinkedIn showcasing

---

## 🚀 Features

* Mark student attendance via REST API
* Store attendance records in a database
* Spring Boot backend with Maven build
* Dockerized application
* Docker Compose with MySQL database
* Clean layered architecture (Controller, Service, Model, Repository)

---

## 🛠 Tech Stack

* **Java 17**
* **Spring Boot**
* **Maven**
* **REST API**
* **MySQL**
* **Docker & Docker Compose**
* **VS Code**

---

## 📁 Project Structure

```
attendance-service/
│── src/
│   └── main/
│       ├── java/com/attendx/
│       │   ├── controller/
│       │   ├── service/
│       │   ├── repository/
│       │   ├── model/
│       │   └── AttendXApplication.java
│       └── resources/
│           └── application.properties
│── Dockerfile
│── docker-compose.yml
│── pom.xml
│── README.md
```

---

## ⚙️ Prerequisites

Make sure the following are installed:

* Java 17
* Maven
* Docker Desktop (must be running)
* VS Code

---

## ▶️ Running the App Locally (Without Docker)

```bash
mvn clean spring-boot:run
```

App will start at:

```
http://localhost:8080
```

---

## 🐳 Running with Docker (Recommended)

### Step 1: Start Docker Desktop

Make sure Docker Desktop is **running in the background**.

### Step 2: Build & Run Containers

```bash
docker compose up --build
```

### Step 3: Access Application

```
http://localhost:8080
```

MySQL runs internally via Docker Compose.

---

## 📌 API Usage (Postman)

### Endpoint

```
POST /attendance/mark
```

### Headers

```
Content-Type: application/json
```

### Body (raw JSON)

```json
{
  "studentName": "Vedika Sapra",
  "studentRoll": "A101",
  "present": true
}
```

---

## 🧪 Common Issues & Fixes

### Docker not running

❌ `Cannot connect to Docker daemon`

✅ **Fix:** Open Docker Desktop and wait until it says *Running*

---

### MySQL Host Error

❌ `UnknownHostException: mysql-db`

✅ Ensure:

* You are using `docker compose up`
* Database host is set to `mysql-db` (service name)

---

### Maven Test Failure (DB not ready)

You can skip tests:

```bash
mvn clean install -DskipTests
```

---

## 🌟 Why This Project Matters

* Shows **real-world backend development**
* Demonstrates **Docker + Java integration**
* Easy to explain in interviews
* Clean and extendable architecture

---

## 📈 Future Enhancements

* User authentication
* Attendance reports
* Admin dashboard
* Frontend integration

---

## 👩‍💻 Author

**Vedika Sapra**
Java | Spring Boot | Docker | DevOps Learner

---

⭐ If you like this project, give it a star on GitHub!

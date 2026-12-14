# DevConnect 🚀

DevConnect is a RESTful backend application built using Java, Spring Boot, Spring Data JPA, and PostgreSQL. It provides APIs to manage developers and projects, including creating, retrieving, updating, and searching records.

## 🛠️ Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- REST APIs
- IntelliJ IDEA

## 📁 Project Structure

```text
src/main/java/com/devconnect/DevConnect/
│
├── controller/
│   ├── DeveloperController.java
│   └── ProjectController.java
│
├── dto/
│   ├── developer/
│   └── project/
│
├── model/
│   ├── Developer.java
│   ├── Project.java
│   ├── ProjectMember.java
│   └── Skill.java
│
├── repository/
│
├── service/
│
└── DevConnectApplication.java
```

## ⚙️ Setup and Installation

### 1. Clone the repository

```bash
git clone https://github.com/Muskan-Bhardwaj/DevConnect.git
cd DevConnect
```

### 2. Configure PostgreSQL

Create a PostgreSQL database named:

```text
devconnectB
```

Configure your database credentials in:

`src/main/resources/application.properties`

Use your own PostgreSQL username and password.

### 3. Run the application

On Windows:

```bash
.\mvnw.cmd spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## 👩‍💻 Developer APIs

Base URL: `/api/v1/developers`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/developers` | Create developer |
| GET | `/api/v1/developers` | Get all developers |
| GET | `/api/v1/developers/{id}` | Get developer by ID |
| PUT | `/api/v1/developers/{id}` | Replace developer |
| PATCH | `/api/v1/developers/{id}` | Partially update developer |
| GET | `/api/v1/developers/search?skill=Java` | Search developers by skill |

## 📂 Project APIs

Base URL: `/api/v1/projects`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/projects` | Create project |
| GET | `/api/v1/projects` | Get all projects |
| GET | `/api/v1/projects/{id}` | Get project by ID |
| PUT | `/api/v1/projects/{id}` | Replace project |
| PATCH | `/api/v1/projects/{id}` | Partially update project |
| GET | `/api/v1/projects/developer/{developerId}` | Get projects by developer ID |

## 📝 Sample Request

### Create Developer

```json
{
  "name": "Test Developer",
  "email": "test@example.com",
  "phoneNumber": "9876543210",
  "bio": "Java and Spring Boot developer",
  "yearsOfExperience": 1,
  "gitHubUrl": "testdev",
  "linkedInUrl": "https://linkedin.com/in/testdev"
}
```

### Create Project

```json
{
  "title": "DevConnect Platform",
  "description": "A platform connecting developers",
  "status": "OPEN",
  "ownerId": 1
}
```

## 🗄️ Database

PostgreSQL is used for persistent storage.

Spring Data JPA handles database operations and entity relationships.

## 👩‍💻 Author

**Muskan Bhardwaj**

GitHub: https://github.com/Muskan-Bhardwaj

---

This project was developed as part of the DevConnect Lab assignment.
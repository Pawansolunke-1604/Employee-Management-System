# Employee Management System (EMS)

A full-stack web application for managing employee records, built with a Spring Boot backend and a React (Vite) frontend, backed by MySQL.

## Tech Stack

**Backend**
- Java (Spring Boot)
- Maven
- MySQL
- BCrypt (password hashing)

**Frontend**
- React
- Vite
- ESLint

## Project Structure

```
ems-frontend/
└── ems-frontend/
    ├── public/
    ├── src/
    ├── .gitignore
    ├── eslint.config.js
    ├── index.html
    ├── package.json
    ├── package-lock.json
    ├── vite.config.js
    └── README.md

ems/
└── ems/
    ├── .idea/
    ├── ems/
    │   ├── .mvn/
    │   ├── src/
    │   │   ├── main/
    │   │   └── test/java/com/ems/ems
    │   ├── .gitattributes
    │   ├── .gitignore
    │   ├── mvnw
    │   ├── mvnw.cmd
    │   └── pom.xml
```

## Features

- Employee record management (create, view, update, delete)
- Secure authentication with BCrypt password hashing
- MySQL-backed persistent storage
- Clean separation between frontend (React) and backend (Spring Boot REST API)

## Getting Started

### Prerequisites

- Java 17+ and Maven
- Node.js and npm
- MySQL Server

### Backend Setup

```bash
cd ems/ems
# configure your MySQL connection in src/main/resources/application.properties
./mvnw spring-boot:run
```

The backend will start on `http://localhost:8080` by default.

### Frontend Setup

```bash
cd ems-frontend/ems-frontend
npm install
npm run dev
```

The frontend will start on `http://localhost:5173` by default.

### Database

1. Create a MySQL database for the project.
2. Update the connection details (URL, username, password) in the backend's `application.properties`.
3. Run the application once to let Spring Boot / Hibernate initialize the schema (or run your own migration/seed script if you have one).

## API Overview

> Update this section with your actual endpoints, e.g.:

| Method | Endpoint | Description |
|--------|----------|--------------|
| GET    | `/api/employees` | Get all employees |
| GET    | `/api/employees/{id}` | Get employee by ID |
| POST   | `/api/employees` | Create a new employee |
| PUT    | `/api/employees/{id}` | Update an employee |
| DELETE | `/api/employees/{id}` | Delete an employee |
| POST   | `/api/auth/login` | Authenticate a user |

## Roadmap / Ideas

- [ ] Role-based access control
- [ ] Employee search and filtering
- [ ] Deployment guide (Docker / cloud hosting)

## License

Add your preferred license here (e.g., MIT).

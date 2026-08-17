# Technical Interview Task for GSR8 Roles

Ford Finance Agreement Management System - A full-stack application for managing customer finance agreements.

## Overview

This application allows Ford customers to view their finance agreements (loans/leases), check balances, interest rates, and get summaries of all their agreements.

## Tech Stack

### Backend
- Java 17
- Spring Boot 3.4.1
- Spring Data JPA
- H2 In-Memory Database
- Gradle
- Lombok
- JUnit 5

### Frontend
- React 18.3.1
- TypeScript 5.6.2
- React Router DOM 6.15.0
- Vite 4.5.0
- Cypress (Testing)

## Prerequisites

- Java 17 or higher
- Gradle (or use gradlew wrapper)
- Node.js 16+ and npm

## Getting Started

### Backend Setup

1. Navigate to the api directory:
```bash
cd api
```

2. Build the application:
```bash
gradle build
# OR if you have gradlew wrapper:
./gradlew build
```

3. Run tests:
```bash
gradle test
# OR:
./gradlew test
```

4. Run the application:
```bash
gradle bootRun
# OR:
./gradlew bootRun
```

The backend API will start on `http://localhost:8080`

**H2 Console**: Access at `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

### Frontend Setup

1. Navigate to the ui directory:
```bash
cd ui
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm start
```

The frontend will start on `http://localhost:10000`

4. Run tests:
```bash
npm test
```

## API Endpoints

### Users
- `GET /users` - List all users
- `GET /users/details` - Get user details (requires `x-user-id` header)
- `POST /users` - Create a new user

### Agreements
- `GET /users/agreements` - Get all agreements for a user (requires `x-user-id` header)
- `GET /users/agreements/summary` - Get agreement summary (requires `x-user-id` header)

### Session
- `POST /session` - Create a session by email

## Initial Data

The application comes pre-loaded with:
- 5 users
- 10 finance agreements

See `api/src/main/resources/data.sql` for details.

## Testing

### Backend Tests
```bash
cd api
gradle test
```

### Frontend Tests
```bash
cd ui
npm test                # Run component tests
npm run cypress:unit    # Open Cypress component tests
npm run cypress:e2e     # Open Cypress E2E tests
```

## Project Structure

```
ford-test/
├── api/                    # Spring Boot backend
│   └── src/
│       ├── main/
│       │   ├── java/
│       │   │   └── com/interview/financeApi/
│       │   │       ├── controllers/
│       │   │       ├── services/
│       │   │       ├── repositories/
│       │   │       ├── models/
│       │   │       ├── configuration/
│       │   │       └── utils/
│       │   └── resources/
│       │       ├── application.properties
│       │       └── data.sql
│       └── test/
└── ui/                     # React frontend
    └── src/
        ├── api/
        ├── components/
        ├── pages/
        ├── types/
        └── utils/
```

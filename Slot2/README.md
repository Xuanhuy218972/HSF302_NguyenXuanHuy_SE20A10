# JPA Demo - HSF302

Spring Boot JPA application with H2 in-memory database.

## Features

- CRUD operations on `Student` entity
- JPA/Hibernate for data access
- H2 database (in-memory)
- Unit tests with Spring Boot Test


## Entity

```
Student
├── id (Long, auto-generated)
├── fullName (String)
├── email (String, unique)
└── age (Integer)
```

## Service Methods

| Method | Description |
|--------|-------------|
| `createStudent(name, email, age)` | Insert new student |
| `getStudentById(id)` | Read student by ID |
| `updateStudent(id, name, email, age)` | Update existing student |
| `deleteStudent(id)` | Delete student by ID |
| `printAll()` | Print all students |

## Database Console

Access H2 console at: `http://localhost:8080/h2-console`

# JUnit Test Suites & Mockito

## Project Overview
This project demonstrates unit testing in Java using JUnit 5 and Mockito. It focuses on testing Student Management Service operations without requiring an actual database connection.

## Technologies Used
- Java 17
- Maven
- JUnit 5
- Mockito
- IntelliJ IDEA

## Project Structure

```text
JUnit_Test_Suites_Mockito/
├── src/
│   ├── main/java/com/example/JUnit_Test_Suites_Mockito/
│   │   ├── Student.java
│   │   ├── StudentRepository.java
│   │   └── StudentService.java
│   │
│   └── test/java/com/example/JUnit_Test_Suites_Mockito/
│       ├── StudentRepositoryTest.java
│       ├── StudentServiceTest.java
│       └── StudentServiceTestSuite.java
│
└── pom.xml
```

## Features Implemented

### 1. Student Management Operations
- Add Student
- Get Student by ID
- Update Student
- Delete Student
- Input validation
- Student not-found handling

### 2. JUnit Testing
- `@Test`
- `@ExtendWith`
- `assertEquals()`
- `assertThrows()`
- `assertTrue()`
- `assertFalse()`

### 3. Mockito Testing
- `@Mock`
- `@InjectMocks`
- `when().thenReturn()`
- `verify()`
- `times()`
- `never()`
- `anyInt()`
- `verifyNoInteractions()`

### 4. Test Suite
JUnit Test Suite groups `StudentRepositoryTest` and `StudentServiceTest` so both can be executed together.

## Testing Strategy

Mockito is used to simulate repository responses. This allows service-layer logic to be tested independently without connecting to a real database.

The service tests cover:
- Successful CRUD operations
- Invalid student IDs
- Invalid student details
- Student not found
- Repository method interactions

**Note:** `StudentRepositoryTest` verifies configured mock behaviour; it does not test a real database implementation.

## Running Tests

Run individual test classes:
- `StudentRepositoryTest`
- `StudentServiceTest`

To execute all tests together, run:

`StudentServiceTestSuite`

Alternatively, execute all tests using Maven:

```bash
mvn test
```

## Learning Outcomes
- Understanding unit testing with JUnit 5.
- Creating mock objects using Mockito.
- Injecting mock dependencies into service classes.
- Verifying method interactions.
- Grouping test classes using JUnit Test Suites.
- Testing business logic independently of database connectivity.

## Conclusion
This project demonstrates how JUnit 5 and Mockito can be used together to create maintainable and independent unit tests for Java applications.

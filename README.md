# Mockito Sample Project

This is a sample project demonstrating how to use Mockito for unit testing in Java.

## Project Structure

```
Mockito/
├── src/
│   ├── main/java/com/example/mockitosample/  # Production code
│   └── test/java/com/example/mockitosample/  # Test code
├── build.gradle
└── README.md
```

## Components

- `UserService` - The service class to be tested
- `User` - Entity class
- `UserRepository` - Interface for data access
- `UserServiceTest` - Mockito unit tests

## Dependencies

- JUnit 5 for testing framework
- Mockito Core for mocking dependencies

## How to Run Tests

1. Make sure you have Gradle installed
2. Navigate to the project directory:
   ```bash
   cd /Volumes/ai/tool/java/Mockito
   ```
3. Run the tests:
   ```bash
   ./gradlew test
   ```

## Sample Test Scenarios

The `UserServiceTest` demonstrates:
- Mocking repository methods with `when().thenReturn()`
- Using `@Mock` and `@InjectMocks` annotations
- Verifying method calls with `verify()`
- Testing different scenarios (success, failure, edge cases)

## Why Use Mockito?

Mockito allows you to:
- Isolate the unit under test by mocking dependencies
- Test complex interactions without requiring a database or external services
- Verify that methods are called with the correct parameters
- Test edge cases and error conditions easily

This sample demonstrates basic Mockito usage for unit testing Java applications.
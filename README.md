# Mockito Sample Project

This is a sample project demonstrating how to use Mockito for unit testing in Java and JavaScript.

## Project Structure

```
Mockito/
├── src/
│   ├── main/java/com/example/mockitosample/  # Java production code
│   └── test/java/com/example/mockitosample/  # Java test code
│   ├── main/javascript/  # JavaScript production code
│   └── test/javascript/  # JavaScript test code
├── build.gradle
├── package.json
└── README.md
```

## Components (Java)

- `UserService` - The service class to be tested
- `User` - Entity class
- `UserRepository` - Interface for data access
- `UserServiceTest` - Mockito unit tests

## Components (JavaScript)

- `calculator.js` - JavaScript utility functions for testing
- `calculator.test.js` - Jest tests for the calculator functionality
- `textarea-validator.js` - JavaScript DOM manipulation for JSP text area validation and button events
- `textarea-validator.test.js` - Jest tests for JSP DOM operations (text area input validation, button click events)
- `setup-dom.js` - Jest setup file to create mock DOM environment for testing JSP pages

## Dependencies

### Java
- JUnit 5 for testing framework
- Mockito Core for mocking dependencies

### JavaScript
- Jest for JavaScript testing framework
- Babel-Jest for modern JS syntax support

## How to Run Tests

### Java Tests
1. Make sure you have Gradle installed
2. Navigate to the project directory:
   ```bash
   cd /Volumes/mydrive/tool/java/Mockito
   ```
3. Run the Java tests:
   ```bash
   ./gradlew test
   ```

### JavaScript Tests
1. Make sure you have Node.js and npm installed
2. Navigate to the project directory:
   ```bash
   cd /Volumes/mydrive/tool/java/Mockito
   ```
3. Install JavaScript dependencies:
   ```bash
   npm install
   ```
4. Run the JavaScript tests:
   ```bash
   npm test
   ```

**For JSP DOM Testing:** The `textarea-validator.test.js` requires a DOM environment. Jest is configured to use jsdom with the setup-dom.js file which provides mock DOM elements for testing JSP page interactions.

## Sample Test Scenarios

### Java (Mockito)
The `UserServiceTest` demonstrates:
- Mocking repository methods with `when().thenReturn()`
- Using `@Mock` and `@InjectMocks` annotations
- Verifying method calls with `verify()`
- Testing different scenarios (success, failure, edge cases)

### JavaScript (Jest)
The `calculator.test.js` demonstrates:
- Testing basic arithmetic operations (add, subtract, multiply, divide)
- Testing edge cases and error conditions
- Using `describe()` and `test()` blocks for organized test structure
- Verifying exceptions with `toThrow()`

## Why Use Mockito and Jest?

**Mockito (Java):** Allows you to:
- Isolate the unit under test by mocking dependencies
- Test complex interactions without requiring a database or external services
- Verify that methods are called with the correct parameters
- Test edge cases and error conditions easily

**Jest (JavaScript):** Allows you to:
- Write clean, readable tests with intuitive syntax
- Isolate JavaScript functions and modules for unit testing
- Test error conditions and edge cases easily
- Generate code coverage reports to identify untested code

This sample demonstrates basic Mockito usage for unit testing Java applications and Jest usage for unit testing JavaScript applications.
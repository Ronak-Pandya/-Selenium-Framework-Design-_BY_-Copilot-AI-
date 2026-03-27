# Selenium TestNG Framework

This project is a Java Selenium framework using TestNG and Page Object Model for `https://automationexercise.com/`.

## Project Structure

- `src/test/java/tests` - Test classes
- `src/test/java/pages` - Page Object classes
- `src/test/java/base` - Base test setup and teardown
- `src/test/java/utils` - Driver, config, wait, and screenshot utilities
- `src/test/java/listeners` - TestNG listeners
- `src/test/resources/config.properties` - Runtime config values
- `testng.xml` - Test suite configuration

## Run Tests

```powershell
mvn clean test
```

## Override Browser or Base URL

```powershell
mvn clean test -Dbrowser=firefox
mvn clean test -DbaseUrl=https://automationexercise.com/
```

## Notes

- Browser drivers are handled automatically via WebDriverManager.
- Screenshots are captured on failures in `test-output/screenshots`.


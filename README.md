# Selenium Test Project

## Project Description

This is a **Selenium WebDriver** test automation project built with **Java** and **Maven**. It provides a foundation for writing automated browser tests using Selenium WebDriver, enabling automated testing of web applications across different browsers.

## Features

- Automated browser testing using Selenium WebDriver
- Chrome browser support (with automatic driver management via Selenium Manager)
- Maven build automation
- Java 17 compatibility
- Easy-to-extend test framework

## Prerequisites

Before running the tests, ensure you have the following installed:

- **Java Development Kit (JDK)** - Version 17 or higher
- **Maven** - Version 3.6 or higher
- **Git** (optional, for version control)

### Installation

1. **Install Java 17+**
   - Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
   - Verify installation: `java -version`

2. **Install Maven**
   - Download from [Apache Maven](https://maven.apache.org/download.cgi)
   - Verify installation: `mvn -version`

## Project Structure

```
Selenium_test/
├── pom.xml                          # Maven configuration file
├── README.md                        # Project documentation
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── first_test.java     # Sample Selenium test (Google homepage)
│   │   │   └── org/example/
│   │   │       └── Main.java       # Template main class
│   │   └── resources/              # Test resources (if needed)
│   └── test/
│       └── java/                   # Test classes
└── target/                         # Build output (generated)
```

## Dependencies

- **Selenium Java**: 4.43.0 - WebDriver automation framework for browser testing

## Getting Started

### 1. Clone or Navigate to the Project
```bash
cd "d:\Akarsh\Akarsh Projects\YCCE Projects\Selenium_test"
```

### 2. Build the Project
```bash
mvn clean install
```

This command will:
- Clean previous build artifacts
- Download all dependencies
- Compile the source code

### 3. Run the Sample Test
```bash
mvn exec:java -Dexec.mainClass="first_test"
```

Or run directly with Java:
```bash
java -cp target/classes:target/dependency/* first_test
```

## Sample Test: first_test.java

The included sample test demonstrates basic Selenium WebDriver usage:

```java
// Opens Google Chrome browser
// Navigates to https://www.google.com
// Maximizes the browser window
// Prints the page title
// Closes the browser
```

### What it does:
1. Initializes ChromeDriver (automatic driver binary management via Selenium Manager)
2. Navigates to Google homepage
3. Maximizes the browser window
4. Retrieves and prints the page title
5. Cleanly closes the browser

## Writing Your First Test

Create a new test file or modify `first_test.java`:

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Chrome.ChromeDriver;

public class MyTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        
        try {
            // Your test code here
            driver.get("https://example.com");
            String title = driver.getTitle();
            System.out.println("Title: " + title);
        } finally {
            driver.quit(); // Always close the browser
        }
    }
}
```

## Selenium WebDriver Key Methods

- `driver.get(url)` - Navigate to a URL
- `driver.findElement()` - Find elements on the page
- `element.click()` - Click an element
- `element.sendKeys()` - Type text into an input
- `driver.getTitle()` - Get page title
- `driver.manage().window().maximize()` - Maximize window
- `driver.quit()` - Close the browser

## Browser Support

Currently configured for:
- **Chrome** via ChromeDriver

To add other browsers, update `pom.xml` with additional Selenium bindings:
- Firefox: `selenium-firefox-driver`
- Edge: `selenium-edge-driver`
- Safari: `selenium-safari-driver`

## Maven Commands

| Command | Description |
|---------|-------------|
| `mvn clean` | Remove build artifacts |
| `mvn compile` | Compile source code |
| `mvn test` | Run tests |
| `mvn package` | Create JAR file |
| `mvn clean install` | Clean and build with dependencies |

## Troubleshooting

### Issue: Driver not found
- **Solution**: Ensure you have an internet connection for Selenium Manager to download the ChromeDriver binary

### Issue: Chrome not installed
- **Solution**: Install Google Chrome from [google.com/chrome](https://www.google.com/chrome)

### Issue: Build fails
- **Solution**: Run `mvn clean install -U` to force download of latest dependencies

## Project Metadata

- **Group ID**: org.example
- **Artifact ID**: Selenium_test
- **Version**: 1.0-SNAPSHOT
- **Source/Target**: Java 17
- **Encoding**: UTF-8

## Next Steps

1. Extend the test framework with more test cases
2. Add assertion libraries (e.g., JUnit, TestNG)
3. Implement Page Object Model pattern
4. Set up CI/CD pipeline for automated test execution
5. Add reporting capabilities

## Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [WebDriver API](https://www.selenium.dev/selenium/docs/api/java/)
- [Maven Guide](https://maven.apache.org/guides/)

## License

This project is open source and available under the MIT License.

## Author

Created for YCCE Projects

---

For more information or questions, refer to the [Selenium Official Documentation](https://www.selenium.dev/).

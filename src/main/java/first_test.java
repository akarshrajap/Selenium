import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class first_test {
    public static void main(String[] args) {
        // 1. Initialize the WebDriver (Selenium Manager handles the driver binary)
        WebDriver driver = new ChromeDriver();

        try {
            // 2. Navigation
            driver.get("https://www.google.com");
            driver.manage().window().maximize();

            // 3. Simple Assertion/Verification
            String title = driver.getTitle();
            System.out.println("Page Title is: " + title);

        } finally {
            // 4. Clean up: Close the browser
            driver.quit();
        }
    }
}
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginTest {

    // Logger object (IMPORTANT: small 'logger')
    private static final Logger logger = LoggerFactory.getLogger(LoginTest.class);

    public static void main(String[] args) {

        logger.info("===== Test Execution Started =====");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        logger.info("Chrome Browser Launched Successfully");

        try {

            // Maximize Window
            driver.manage().window().maximize();
            logger.info("Browser Maximized");

            // Open URL
            driver.get("https://the-internet.herokuapp.com/login");
            logger.info("Navigated to Login Page");

            // Enter Username
            driver.findElement(By.id("username")).sendKeys("tomsmith");
            logger.info("Entered Username");

            // Enter Password
            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
            logger.info("Entered Password");

            // Click Login Button
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            logger.info("Clicked Login Button");

            logger.info("Login Test Completed Successfully");

        } catch (Exception e) {

            logger.error("Exception occurred: " + e.getMessage());

        } finally {

            // Close Browser
            driver.quit();
            logger.info("Browser Closed");
        }

        logger.info("===== Test Execution Finished =====");
    }
}
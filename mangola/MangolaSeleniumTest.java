import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MangolaSeleniumTest {
    public static void main(String[] args) {
        // Set path to your ChromeDriver
        System.setProperty("webdriver.chrome.driver", "C:/path/to/chromedriver.exe");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Open your Mangola app
            driver.get("http://localhost/mangola/");

            // Example: Click Login link
            WebElement loginLink = driver.findElement(By.linkText("Login"));
            loginLink.click();

            // Fill login form
            driver.findElement(By.name("email")).sendKeys("testuser@example.com");
            driver.findElement(By.name("password")).sendKeys("Test@123");
            driver.findElement(By.name("submit")).click();

            // Check if login worked
            if (driver.getPageSource().contains("Welcome")) {
                System.out.println("✅ Login test passed!");
            } else {
                System.out.println("❌ Login test failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}

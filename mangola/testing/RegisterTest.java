import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test
    public void testUserRegistration() {
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.name("name")).sendKeys("Test User");
        driver.findElement(By.name("email")).sendKeys("testuser@example.com");
        driver.findElement(By.name("password")).sendKeys("Test@123");
        driver.findElement(By.name("submit")).click();

        // Check if redirected to login or home
        Assert.assertTrue(driver.getCurrentUrl().contains("login") || 
                          driver.getCurrentUrl().contains("index"));
    }
}

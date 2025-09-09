
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin() {
        driver.findElement(By.linkText("Login")).click();
        driver.findElement(By.name("email")).sendKeys("testuser@example.com");
        driver.findElement(By.name("password")).sendKeys("Test@123");
        driver.findElement(By.name("submit")).click();

        Assert.assertTrue(driver.getPageSource().contains("Welcome") 
                          || driver.getCurrentUrl().contains("index"));
    }
}

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void testLogout() {
        driver.findElement(By.linkText("Logout")).click();

        // After logout, redirected to login page
        Assert.assertTrue(driver.getCurrentUrl().contains("login") 
                          || driver.getPageSource().contains("Login"));
    }
}

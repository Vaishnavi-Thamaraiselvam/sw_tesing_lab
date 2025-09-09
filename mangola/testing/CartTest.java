import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void testAddToCart() {
        driver.findElement(By.linkText("Products")).click();
        driver.findElement(By.xpath("//a[contains(@href, 'add_to_cart.php?product_id=1')]")).click();

        // Redirected to show_cart_items.php
        Assert.assertTrue(driver.getCurrentUrl().contains("show_cart_items"));
    }
}

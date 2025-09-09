import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderTest extends BaseTest {

    @Test
    public void testPlaceOrder() {
        driver.findElement(By.xpath("//a[contains(@href, 'add_to_order.php?product_id=1')]")).click();

        // Should redirect to details_form.php
        Assert.assertTrue(driver.getCurrentUrl().contains("details_form"));
    }
}

import io.github.bonigarcia.wdm.WebDriverManager;

@BeforeClass
public void setUp() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("http://localhost/mangola/");
}


// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.chrome.ChromeDriver;
// import org.testng.annotations.AfterClass;
// import org.testng.annotations.BeforeClass;

// public class BaseTest {
//     protected WebDriver driver;

//     @BeforeClass
//     public void setUp() {
//         System.setProperty("webdriver.chrome.driver", "C:/path/to/chromedriver.exe");
//         driver = new ChromeDriver();
//         driver.manage().window().maximize();
//         driver.get("http://localhost/mangola/");
//     }

//     @AfterClass
//     public void tearDown() {
//         if (driver != null) {
//             driver.quit();
//         }
//     }
// }

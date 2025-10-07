import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserTesting {

    public static void runTest(WebDriver driver) {
        try {
            driver.get("https://practicetestautomation.com/practice-test-login/");
            driver.manage().window().maximize();

            driver.findElement(By.id("username")).sendKeys("student");
            driver.findElement(By.name("password")).sendKeys("Password123");
            driver.findElement(By.id("submit")).click();

            String act_url = driver.getCurrentUrl();
            String desired_url = "https://practicetestautomation.com/logged-in-successfully/";

            if (act_url.equals(desired_url)) {
                System.out.println("✅ PASS - Login successful on " + driver.getClass().getSimpleName());
            } else {
                System.out.println("❌ FAIL - Login failed on " + driver.getClass().getSimpleName());
            }
        } finally {
            driver.quit();
        }
    }

    public static void main(String[] args) {
        // Chrome
        WebDriverManager.chromedriver().setup();
        runTest(new ChromeDriver());

        // Firefox
        WebDriverManager.firefoxdriver().setup();
        runTest(new FirefoxDriver());

        // Edge
        WebDriverManager.edgedriver().setup();
        runTest(new EdgeDriver());
    }
}

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;


import java.util.Scanner;

public class CrossPlatformTesting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask user for browser choice
        System.out.print("Enter browser (chrome / firefox ): ");
        String browser = sc.nextLine();
        WebDriver driver = null;

        // Setup browser driver dynamically
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            System.out.println("❌ Invalid browser choice!");
            sc.close();
            return;
        }

        // Navigate to the login page
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();

        // Enter username
        driver.findElement(By.id("username")).sendKeys("student");

        // Enter password
        driver.findElement(By.name("password")).sendKeys("Password123");

        // Click login button
        driver.findElement(By.id("submit")).click();

        // Verify URL
        String act_url = driver.getCurrentUrl();
        String desired_url = "https://practicetestautomation.com/logged-in-successfully/";

        if (act_url.equals(desired_url)) {
            System.out.println("✅ PASS - Login successful!");
        } else {
            System.out.println("❌ FAIL - Login failed!");
        }

        // Close resources
        driver.quit();
        sc.close();
    }
}

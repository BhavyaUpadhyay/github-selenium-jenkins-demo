import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumLoginpage {
    public static void main(String[] args) {

        //1. Open the Chrome browser

        WebDriver driver = new ChromeDriver();
        //navigate to the URl
        //Navigate to the login page
        driver.get("https://practicetestautomation.com/practice-test-login/");

        //Maximize the window
        driver.manage().window().maximize();

        //Enter valid username
        driver.findElement(By.id("username")).sendKeys("student");  // Corrected to lowercase "username"

        //Enter valid password
        driver.findElement(By.name("password")).sendKeys("Password123");

        //Click on the login button
        driver.findElement(By.id("submit")).click();

        //Verify the URL after login
        String act_url = driver.getCurrentUrl();
        System.out.println(act_url);

        String desired_url = "https://practicetestautomation.com/logged-in-successfully/";
        if (act_url.equals(desired_url)) {
            System.out.println("pass");
        } else {
            System.out.println("fail");
        }


    }
}

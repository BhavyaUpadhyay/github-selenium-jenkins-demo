import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestSetup {
    public static void main(String[] args) {
        //1. Open the Chrome browser

        WebDriver driver = new ChromeDriver();

        //2. Navigate the Url
        driver.get("https://www.google.com");

        //3. Close the browser
        driver.quit();
    }
}
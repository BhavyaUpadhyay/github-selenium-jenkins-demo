import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;


public class WebScrappingExample {

    public static void main(String[] args) {
        // Set the path to the ChromeDriver

        // Initialize the WebDriver
        WebDriver driver = new ChromeDriver();

        // Open the website
        driver.get("https://www.adamchoi.co.uk/teamgoals/detailed");

        // Locate the button for "All matches" and click it
        WebElement allMatchesButton = driver.findElement(By.xpath("//label[@analytics-event='All matches']"));
        allMatchesButton.click();

        // Wait for the dropdown and select "Spain"
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        WebElement box = driver.findElement(By.className("panel-body"));
        Select dropdown = new Select(box.findElement(By.id("country")));
        dropdown.selectByVisibleText("Spain");

        // Wait for the page to load the results
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Get all the rows from the table
        List<WebElement> matches = driver.findElements(By.cssSelector("tr"));

        // Store data in a list
        List<String> allMatches = new ArrayList<>();
        for (WebElement match : matches) {
            allMatches.add(match.getText());
        }

        // Quit the driver
        driver.quit();

        // Write the data to a CSV file
        try {
            FileWriter csvWriter = new FileWriter("tutorial.csv");
            csvWriter.append("goals\n"); // Adding header
            for (String match : allMatches) {
                csvWriter.append(match).append("\n");
            }
            csvWriter.flush();
            csvWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Print the data (optional)
        for (String match : allMatches) {
            System.out.println(match);
        }
    }
}

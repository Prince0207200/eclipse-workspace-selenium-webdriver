package videopkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dynamicTable {

    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.expandtesting.com/dynamic-table?utm_source=chatgpt.com");
        driver.manage().window().maximize();

        // Scroll/move to element
        WebElement move = driver.findElement(By.id("chrome-cpu"));
        Actions ac = new Actions(driver);
        ac.moveToElement(move).perform();
        System.out.println("✅ Moved to Chrome CPU label");

        // Find rows and columns
        List<WebElement> rows = driver.findElements(By.xpath("//*[@id='core']//table/tbody/tr"));
        int rowCount = rows.size();
        int colCount = driver.findElements(By.xpath("//*[@id='core']//table/tbody/tr[1]/td")).size();

        System.out.println("✅ Total Rows: " + rowCount);
        System.out.println("✅ Total Columns: " + colCount);

        // Loop through table
        for (int i = 1; i <= rowCount; i++) {
            for (int j = 1; j <= colCount; j++) {
                WebElement cell = driver.findElement(
                    By.xpath("//*[@id='core']//table/tbody/tr[" + i + "]/td[" + j + "]")
                );
                System.out.print(cell.getText() + " | ");
            }
            System.out.println(); // new line after each row
        }

        driver.quit();
        System.out.println("✅ Browser closed");
    }
}

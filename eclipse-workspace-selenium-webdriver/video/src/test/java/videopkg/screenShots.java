package videopkg;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class screenShots {

    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://chatgpt.com/");
        driver.manage().window().maximize();
        
        Date date=new Date();
        System.out.println("Date "+date);
        String dateFile=date.toString().replace(" ", "-").replace(":", "-");
        System.out.println("newDate"+dateFile);

//        File ss = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        TakesScreenshot ts = (TakesScreenshot) driver;  // Cast WebDriver to TakesScreenshot
        File ss = ts.getScreenshotAs(OutputType.FILE); // Capture screenshot

        
        System.out.println("Temp Screenshot Location: " + ss);

        try {
            FileUtils.copyFile(ss, new File(".//screenshots/screenimq"+dateFile+".png"));
            System.out.println("Screenshot saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving screenshot: " + e.getMessage());
        }

        driver.quit();
    }
}

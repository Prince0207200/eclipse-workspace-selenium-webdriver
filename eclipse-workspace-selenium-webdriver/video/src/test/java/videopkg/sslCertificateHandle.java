package videopkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class sslCertificateHandle {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true); // accept SSL errors

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Correct URL
        driver.get("https://expired.badssl.com/");

        System.out.println("Page title: " + driver.getTitle());

        driver.quit();
    }
}

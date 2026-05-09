package videopkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class authPopup {

		public static String username="admin";
		public static String pass="admin";
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Correct URL
        driver.get("https://"+username+":"+pass+"@the-internet.herokuapp.com/basic_auth");

       

            }
}

package videopkg;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class implicitWaitDemo {

    public static void main(String[] args) throws InterruptedException {
        
        WebDriverManager.chromedriver().setup();
        WebDriver dr = new ChromeDriver();
        System.out.println("✅ Chrome Browser Launched");
//        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
//        WebDriverWait wait =new WebDriverWait(dr,Duration.ofSeconds(10));
        
        Wait<WebDriver> wait=new FluentWait<WebDriver>(dr).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(2));
        dr.get("https://www.w3schools.com/cssref/tryit.php?filename=trycss_sel_hover");
        System.out.println("✅ Navigated to W3Schools Page");

        dr.manage().window().maximize();
        System.out.println("✅ Browser Window Maximized");

        dr.switchTo().frame("iframeResult_0");
        System.out.println("✅ Switched to iframe");

        WebElement ele =wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/a[1]")));
        System.out.println("✅ Element inside iframe located");

        Actions action = new Actions(dr);
        action.moveToElement(ele).perform();
        System.out.println("✅ Mouse hover performed on element");

        dr.switchTo().parentFrame();
        System.out.println("✅ Switched back to parent frame");

        WebElement ele2 = dr.findElement(By.xpath("//*[@id=\"getwebsitebtn\"]"));
        System.out.println("✅ Second element located");

        ele2.click();
        System.out.println("✅ Clicked on second element");

        dr.quit();
        System.out.println("✅ Browser closed and quit successfully");
    }
}

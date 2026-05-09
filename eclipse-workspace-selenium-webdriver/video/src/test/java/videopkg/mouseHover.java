package videopkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class mouseHover {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver dr = new ChromeDriver();

//  //select --single

		dr.get("https://www.w3schools.com/cssref/tryit.php?filename=trycss_sel_hover");
		dr.manage().window().maximize();
		dr.switchTo().frame("iframeResult_0");
		Thread.sleep(2000);
		WebElement ele = dr.findElement(By.xpath("/html/body/a[1]"));
		Actions action=new Actions(dr);
		action.moveToElement(ele);
		action.perform();
		Thread.sleep(2000);
		dr.quit();
		
	}

}

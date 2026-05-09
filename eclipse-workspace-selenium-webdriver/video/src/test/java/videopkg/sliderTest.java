package videopkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sliderTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver dr = new ChromeDriver();



		dr.get("https://www.w3schools.com/howto/tryit.asp?filename=tryhow_css_rangeslider");
		dr.manage().window().maximize();
		WebElement iframe = dr.findElement(By.id("iframeResult"));
		dr.switchTo().frame(iframe);

		Thread.sleep(2000);
		WebElement ele = dr.findElement(By.xpath("//*[@id=\"myRange\"]"));
		Thread.sleep(2000);
		Actions action=new Actions(dr);
		action.dragAndDropBy(ele, 30, 0);
		action.perform();
		Thread.sleep(5000);
		dr.quit();
		
	}

}

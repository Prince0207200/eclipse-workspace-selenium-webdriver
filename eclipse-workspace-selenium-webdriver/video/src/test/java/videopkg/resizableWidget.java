package videopkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class resizableWidget {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver dr = new ChromeDriver();



		dr.get("https://www.w3schools.com/cssref/tryit.php?filename=trycss3_resize");
		dr.manage().window().maximize();
		WebElement iframe = dr.findElement(By.id("iframeResult_0"));
		dr.switchTo().frame(iframe);

		Thread.sleep(2000);
		WebElement ele = dr.findElement(By.xpath("/html/body/div"));
		Thread.sleep(2000);
		Actions action=new Actions(dr);
		action.dragAndDropBy(ele, 330, 350);
		action.perform();
		Thread.sleep(5000);
		dr.quit();
		
	}

}

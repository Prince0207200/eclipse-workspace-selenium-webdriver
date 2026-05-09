package videopkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class basicTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tag_a.asp");
		driver.manage().window().maximize();
		WebElement ele=driver.findElement(By.xpath("//*[@id=\"main\"]/div[12]"));
		Thread.sleep(2000);
		List<WebElement> ele1=ele.findElements(By.tagName("a"));
		for (int i=0;i<ele1.size();i++) {
			System.out.println(ele1.get(i).getAttribute("href"));
		}
		
		driver.quit();
	}

}

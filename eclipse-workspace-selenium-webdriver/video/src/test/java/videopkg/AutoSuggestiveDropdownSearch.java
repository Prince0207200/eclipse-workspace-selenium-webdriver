package videopkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoSuggestiveDropdownSearch  {
	public static void main(String[] args)throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver dr=new ChromeDriver();
		
//  //select --single

		dr.get("https://www.w3schools.com/howto/howto_js_autocomplete.asp");
		dr.manage().window().maximize();
		
		WebElement input=dr.findElement(By.xpath("//*[@id=\"myInput\"]"));
		Thread.sleep(2000);
		input.click();
		Thread.sleep(2000);
		input.sendKeys("fr");
		Thread.sleep(2000);
		input.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		input.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		dr.quit();
	}

}

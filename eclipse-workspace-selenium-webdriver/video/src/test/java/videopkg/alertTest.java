package videopkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class alertTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_alert");
		dr.manage().window().maximize();
		System.out.println("b-frame");
		Thread.sleep(2000);
dr.switchTo().frame("iframeResult");
System.out.println("a-frame");
		Thread.sleep(2000);
		WebElement ele=dr.findElement(By.xpath("/html/body/button"));
		System.out.println("c-frame");
		ele.click();
		Thread.sleep(2000);
		dr.switchTo().alert().accept();
		dr.switchTo().parentFrame();
		WebElement e=dr.findElement(By.xpath("//*[@id=\"textareawrapper\"]/div/div[6]/div[1]/div/div/div/div[5]/pre[10]/span/span[8]"));
			System.out.print(e.getText());
			dr.quit();
		
	}

}

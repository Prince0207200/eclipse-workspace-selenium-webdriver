package videopkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyboardEvents {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver dr = new ChromeDriver();



		dr.get("https://extendsclass.com/text-compare");
		dr.manage().window().maximize();
		System.out.println("Step1");
		Thread.sleep(2000);
		WebElement textarea = dr.findElement(By.xpath("//*[@id=\"dropZone\"]/div[2]/div/div[6]/div[1]/div/div/div/div[5]/div[12]/pre"));
		System.out.println("Step2");
		
		Actions action=new Actions(dr);
		System.out.println("Step3");
		
		action.keyDown(textarea,Keys.CONTROL).sendKeys("a").sendKeys("c").build().perform();
		System.out.println("Step4");
		Thread.sleep(3000);
		System.out.println("Step5");
		WebElement textarea2 = dr.findElement(By.xpath("//*[@id=\"dropZone2\"]/div[2]/div/div[6]/div[1]/div/div/div/div[5]/div[10]/pre"));
		action.keyDown(textarea2,Keys.CONTROL).sendKeys("a").sendKeys("v").build().perform();
		System.out.println("Step6");

		dr.quit();
		
	}

}

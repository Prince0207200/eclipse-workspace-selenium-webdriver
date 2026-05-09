package videopkg;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class multipleWindowHandleSwitchto {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver dr=new ChromeDriver();
		
//  //select --single

		dr.get("https://www.w3schools.com/howto/howto_css_fixed_footer.asp");
		System.out.println("get");
		dr.manage().window().maximize();
		System.out.println("win maximize");
		Thread.sleep(2000);
		
		WebElement ele1= dr.findElement(By.xpath("//*[@id=\"main\"]/p[2]/a"));
		ele1.click();
		System.out.println("try it youself");
		Thread.sleep(2000);
		Set<String> winHandle=dr.getWindowHandles();
		Iterator<String> itr=winHandle.iterator();
		itr.next();
		
		dr.switchTo().window(itr.next());
		Thread.sleep(2000);
		WebElement ele2= dr.findElement(By.xpath("//*[@id=\"runbtn\"]"));
		ele2.click();
		System.out.println("click");
		
		dr.quit();
		
		
		

	}

}

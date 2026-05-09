package videopkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HoverDropdown {
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver dr=new ChromeDriver();
		
//  //select --single

		dr.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select");
		dr.manage().window().maximize();
		dr.switchTo().frame("iframeResult");
		Thread.sleep(2000);
		WebElement ele=dr.findElement(By.xpath("//form/select[@id=\"cars\"]"));
//		Select slect=new Select(ele);
//		slect.selectByValue("opel");
//		dr.findElement(By.xpath("/html/body/form/input")).click();
		List<WebElement> list=ele.findElements(By.tagName("option"));
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i).getText());
		}
		
//		//select --multiple
		
//	dr.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select_multiple");
//		dr.manage().window().maximize();
//		dr.switchTo().frame("iframeResult");
//		Thread.sleep(2000);
//		WebElement ele=dr.findElement(By.xpath("//*[@id=\"cars\"]"));
//		Select slect=new Select(ele);
//		slect.selectByValue("opel");
//		List<WebElement> l1=slect.getAllSelectedOptions();
//		System.out.println(l1.size());
//		slect.selectByIndex(0);
//		List<WebElement> l2=slect.getAllSelectedOptions();
//		System.out.println(l2.size());
//		slect.selectByContainsVisibleText("Audi");
//		List<WebElement> l3=slect.getAllSelectedOptions();
//		System.out.println(l3.size());
//		dr.findElement(By.xpath("/html/body/form/input")).click();
		
// //dropdown by input
		
//		dr.get("https://www.w3schools.com/W3CSS/tryit.asp?filename=tryw3css_dropdown_hover");
//		dr.manage().window().maximize();
//		dr.switchTo().frame("iframeResult");
//		Thread.sleep(2000);
//		WebElement ele=dr.findElement(By.xpath("//button[@class=\"w3-button w3-black\"]"));
//		Actions action=new Actions(dr);
//		action.moveToElement(ele).perform();
//		Thread.sleep(2000);
//		WebElement drop=dr.findElement(By.xpath("/html/body/div/div/div/a[2]"));
//		drop.click();
//		System.out.print(drop.isSelected());
//		
		
		
		
		
	}
}

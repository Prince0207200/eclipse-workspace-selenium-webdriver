package videopkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dragAndDrop {


		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			
			WebDriverManager.chromedriver().setup();
			WebDriver dr = new ChromeDriver();

	//  //select --single

			dr.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml5_draganddrop");
			dr.manage().window().maximize();
			dr.switchTo().frame("iframeResult");
			Thread.sleep(2000);
			WebElement drag = dr.findElement(By.id("img1"));
			WebElement drop = dr.findElement(By.id("div1"));
			Actions action=new Actions(dr);
//			action.dragAndDrop(drag , drop);
			// Calculate offsets for dragAndDropBy
	        int xDrag = drag.getLocation().getX();
	        int yDrag = drag.getLocation().getY();
	        int xDrop = drop.getLocation().getX();
	        int yDrop = drop.getLocation().getY();

	        int xOffset = xDrop - xDrag;
	        int yOffset = yDrop - yDrag;

			action.dragAndDropBy(drag, xOffset, yOffset);
			action.perform();
			Thread.sleep(2000);
			dr.quit();

	}

}

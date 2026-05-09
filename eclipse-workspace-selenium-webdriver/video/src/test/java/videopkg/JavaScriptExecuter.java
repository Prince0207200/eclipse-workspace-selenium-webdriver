package videopkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class JavaScriptExecuter {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver dr = new ChromeDriver();
		dr.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_alert");

		JavascriptExecutor jsExe = (JavascriptExecutor) dr;

		// page title
		String script = "return document.title;";
		String title = (String) jsExe.executeScript(script);
		System.out.println(title);

		dr.switchTo().frame("iframeResult");

		//clickbutton
		jsExe.executeScript("myFunction()");
		

		dr.switchTo().alert().accept();
		
		//highlightBtn
		WebElement btn1 = dr.findElement(By.xpath("/html/body/button"));
		jsExe.executeScript("arguments[0].style.border='3px solid red'", btn1);
		dr.switchTo().parentFrame();
		dr.navigate().to("https://www.w3schools.com");
		
		//scroll
	WebElement signupforfree=	dr.findElement(By.xpath("//*[@id=\"myLearningFromDefault\"]"));
	jsExe.executeScript("arguments[0].scrollIntoView(true)", signupforfree);
		dr.quit();

	}

}

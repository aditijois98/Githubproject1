package selenium2026;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scroll {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//need to create javascriptexecutor object
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement target =driver.findElement(By.xpath("//h2[text()=' It’s All About Health']"));
		
		//scroll till the element
		//js.executeScript("arguments[0].scrollIntoView(true);",target);
		Thread.sleep(2000);
		
		//scroll till the element with smooth behavior
		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", target);
		
		//scroll till the end of the page
//		js.executeScript("window.scrollTo(0,document.body.scrollHeight)" );
		
		//scroll to top
//		js.executeScript("window.scrollTo(0,-document.body.scrollHeight)" );

	}

}

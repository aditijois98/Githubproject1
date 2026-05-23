package selenium2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class incognitotab {

	public static void main(String[] args)  throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions oc=new ChromeOptions();
		oc.addArguments("--Incognito");
		WebDriver driver=new ChromeDriver(oc);
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	WebElement frame=	driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
	Thread.sleep(2000);
	driver.switchTo().frame(frame);
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[text()='Login']")).click();

	}

}

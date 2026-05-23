package selenium2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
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

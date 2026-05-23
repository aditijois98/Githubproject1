package selenium2026;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertpopup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//accept alert
		//driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
		Thread.sleep(2000);
		//driver.switchTo().alert().accept()

		
		//dismmis alert
		driver.findElement(By.xpath("//button[text()='Confirmation Alert']")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		
		//sendkey to alert
//		driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
//		Thread.sleep(2000);
//		Alert myalert=driver.switchTo().alert();
//		myalert.sendKeys("aditi");
//		myalert.accept();
	}

}

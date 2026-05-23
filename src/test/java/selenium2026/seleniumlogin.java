package selenium2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class seleniumlogin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		Thread.sleep(2000);
		Actions ac=new Actions(driver);
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//label[text()='Username']")).sendKeys("aditi");
		//driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("ajay111");
		Thread.sleep(2000);
		//using keyboard action for user role
		
		ac.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
		//ac.keyDown(Keys.CONTROL).sendKeys("ESS").keyUp(Keys.CONTROL).build().perform();
		
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//span[text()='PIM']")).click();
	}

}

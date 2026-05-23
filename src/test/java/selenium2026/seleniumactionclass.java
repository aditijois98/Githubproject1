package selenium2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class seleniumactionclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		//driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		Actions ac=new Actions(driver);
		//ac.click(driver.findElement(By.xpath("//button[text()='Simple Alert']"))).build().perform();
		//ac.click(driver.findElement(By.xpath("//button[text()='Confirmation Alert']"))).build().perform();
		
		//hover action
		//ac.moveToElement(driver.findElement(By.xpath("//button[text()='Point Me']"))).build().perform();
		//ac.moveToElement(driver.findElement(By.xpath("//span[text()='CATEGORIES']"))).build().perform();
		
		//double click
		
		//ac.doubleClick(driver.findElement(By.xpath("//button[text()='Copy Text']"))).build().perform();
		
		//drag and drop
		WebElement drag=driver.findElement(By.xpath("//p[text()='Drag me to my target']"));
		WebElement drop=driver.findElement(By.xpath("//p[text()='Drop here']"));
		ac.dragAndDrop(drag, drop).build().perform();

	}

}

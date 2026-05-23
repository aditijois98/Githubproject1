package selenium2026;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practiseonshopniox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://shopnix.io/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		//first form
		driver.findElement(By.xpath("//a[text()='Create Store ']")).click();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("xyz");
		driver.findElement(By.xpath("//input[@id='email_id']")).sendKeys("aditirja22@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("as123");
		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("48655353");
		List<WebElement> close=driver.findElements(By.xpath("//button[@data-dismiss='modal']"));
		close.get(1).click();
		//driver.switchTo().alert().dismiss();
		
		//second form
		driver.findElement(By.xpath("//a[text()='Schedule A Demo']")).click();
		driver.findElement(By.xpath("//input[@id='req-name']")).sendKeys("aditi");
		driver.findElement(By.xpath("//input[@id='req-email_id']")).sendKeys("aditirja2014");
		driver.findElement(By.xpath("//input[@id='req-mobile']")).sendKeys("9865443535");
		driver.findElement(By.xpath("//input[@id='req-date_pick']")).click();
//		while(true) {
//			String monthyear=driver.findElement(By.xpath("//th[text()='30 April 2026']")).getText();
//			if(monthyear.equals("April2026")) {
//				break;
//			}else {
//				driver.findElement(By.xpath("//span[@class='glyphicon glyphicon-arrow-right']")).click();
//			}
//		}
		
		//driver.findElement(By.xpath("//td[@class='day today active']")).click();
		//driver.findElement(By.xpath("//span[@class='hour disabled active hour_pm']")).click();
		//List<WebElement> date=driver.findElements(By.xpath("//th[text()='Today']"));
		//date.get(1).click();
		
		List<WebElement> close2=driver.findElements(By.xpath("//button[@data-dismiss='modal']"));
		close2.get(2).click();
		
		//click on features
		driver.findElement(By.xpath("//a[text()='Features']")).click();
		List<WebElement> target=driver.findElements(By.xpath("//a[text()=' more...']"));
		target.get(5).click();
	}

}

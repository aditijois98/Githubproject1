package selenium2026;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class datepicker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		//simple selection of current date and month
//		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
//		driver.findElement(By.xpath("//a[text()='29']")).click();
		
		//we want to select any month or year we have to use while loop
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		while(true) {
			String month=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String year=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if(month.equals("June") && year.equals("2026")) {
				driver.findElement(By.xpath("//a[text()='29']")).click();
			}else {
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			}
		}
		
	}

}

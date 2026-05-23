package selenium2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumpractisetextbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='banner-name']")).sendKeys("aditi");
		driver.findElement(By.xpath("//input[@id='banner-email']")).sendKeys("aditirja@gmail.com");
		driver.findElement(By.xpath("//input[@id='banner-phone']")).sendKeys("553446333");
		driver.findElement(By.xpath("//input[@id='contact-name']")).sendKeys("akshara");
		driver.findElement(By.xpath("//input[@id='contact-email']")).sendKeys("ajjhs1234@gmail.com");
		driver.findElement(By.xpath("//input[@id='contact-phone']")).sendKeys("87635533");

	}

}

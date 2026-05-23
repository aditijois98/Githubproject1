package selenium2026;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class medimetionpractise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		Actions ac=new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Doctor']"))).build().perform();
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Nursing Home']"))).build().perform();
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Medical Store']"))).build().perform();
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Blood Bank']"))).build().perform();
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Physio Therapist']"))).build().perform();
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Diagnostic Center']"))).build().perform();
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Dietitian']"))).build().perform();
		ac.moveToElement(driver.findElement(By.xpath("//img[@alt='Orthotic']"))).build().perform();
		driver.findElement(By.xpath("//a[text()='Login']")).click();
		driver.findElement(By.xpath("//input[@id='UserUsername']")).sendKeys("aditi");
		driver.findElement(By.xpath("//input[@id='UserPassword']")).sendKeys("asdiejj");
	}

}

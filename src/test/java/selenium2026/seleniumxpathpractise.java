package selenium2026;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumxpathpractise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("aditi");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("aditirja2014");
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9755262");
		driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("sreeyaserenity,nandakumarlayout,banglore");
		//driver.findElement(By.xpath("//input[@id='female']")).click();
		driver.findElement(By.xpath("//input[@value='monday']")).click();
		
		//we want to click morethan one element we r using for loop
		List<WebElement> radiobutton=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='radio']"));
		for(int i=0;i<radiobutton.size();i++) {
			radiobutton.get(i).click();
			Thread.sleep(2000);
		}
		
		//for checkboxes 
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		for(int i=0;i<checkboxes.size();i++) {
			if(checkboxes.get(i).isSelected()) {
				continue;
			}else {
			checkboxes.get(i).click();
			Thread.sleep(2000);
			}
		}

	}

}

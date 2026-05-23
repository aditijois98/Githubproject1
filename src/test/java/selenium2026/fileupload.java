package selenium2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fileupload {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//single file upload
		
//		WebElement single=driver.findElement(By.xpath("//input[@id='singleFileInput']"));
//		single.sendKeys("C:\\Users\\pc\\Downloads\\Application Report - 9469682 (1).pdf");
		
		//if we want to upload multiple files
		WebElement multiple=driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));
		//multiple.sendKeys("C:\\Users\\pc\\Desktop\\Aditi RJA\\java notes\\Java for Tester complete notes.pdf\n"+"C:\\Users\\pc\\Desktop\\Aditi RJA\\java notes\\Jenkins Notes 2.pdf");
		
		//multiple.sendKeys("C:\\Users\\pc\\Downloads\\Application Report - 9469682 (1).pdf\n"+"C:\\\\Users\\\\pc\\\\Downloads\\\\Application Report - 9469682 (1).pdf");
	}

}

package selenium2026;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class seleniumdropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//this is done manually to select one value from the dropdown
		driver.findElement(By.xpath("//select[@id='country']")).click();
		driver.findElement(By.xpath("//option[ @value='france']")).click();
		
		//for select the option and find the length and size of the list
		
		WebElement country=driver.findElement(By.xpath("//select[@id='country']"));
		Select dropdown=new Select(country);
		dropdown.selectByIndex(2);//with the help of index we r fetching the value of dropdown
		
		//to get the size and length of the dropdown
		List<WebElement> dp=dropdown.getOptions();//getoptions is the function to get the each and every element in the dropdown
		System.out.println(dp.size());
		
		for(int i=0;i<dp.size();i++) {
			System.out.println(dp.get(i).getText());
		}
	}

}

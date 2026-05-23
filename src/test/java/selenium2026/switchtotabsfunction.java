package selenium2026;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class switchtotabsfunction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Meta Store']")).click();
		Set<String> set1=driver.getWindowHandles();
		List<String> list1=new ArrayList<>(set1);
		System.out.println(list1);
		String tab1=list1.get(0);
		String tab2=list1.get(1);
		driver.switchTo().window(tab1);
		System.out.println(driver.getTitle());
		driver.switchTo().window(tab2);
		System.out.println(driver.getCurrentUrl());
		
		
	}

}

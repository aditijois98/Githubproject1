package selenium2026;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumcheckboxpractise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.get("https://artoftesting.com/samplesiteforselenium");
        driver.manage().window().maximize();
        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@type='checkbox']"));
        for(int i=0;i<checkboxes.size();i++) {
        	checkboxes.get(i).click();
        	Thread.sleep(2000);
        }
	}

}

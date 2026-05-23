package selenium2026;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		WebElement table= driver.findElement(By.xpath("//table[@name='BookTable']"));
	List<WebElement> rows= table.findElements(By.tagName("tr"));
	for(WebElement row : rows) {
		List<WebElement> cols=row.findElements(By.cssSelector("th,td"));
		for(WebElement col:cols) {
			System.out.print(col.getText()+" ");
		}
		System.out.println();
	}
	
		
//		WebElement table=driver.findElement(By.xpath("//table[@id='taskTable']"));
//		List<WebElement> rows=table.findElements(By.tagName("tr"));
//		for(WebElement row:rows) {
//			List<WebElement> cols=row.findElements(By.cssSelector("th,td"));
//			for(WebElement col:cols) {
//				System.out.print(col.getText()+" ");
//				
//			}
//			System.out.println();
//		}
	
	

	}

}

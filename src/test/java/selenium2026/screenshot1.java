package selenium2026;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class screenshot1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		//WebElement screenshot=	driver.findElement(By.xpath("//div[@class='big-circle']"));
		WebElement screenshot=driver.findElement(By.tagName("body"));
		File source=screenshot.getScreenshotAs(OutputType.FILE);
		File target=new File("C:\\Users\\pc\\eclipse-workspace\\selenium2026\\src\\test\\java\\selenium2026\\screenshotimg\\body.png");
		source.renameTo(target);
	}

}

package understandingselenium;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class UnderstandingWaits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/dynamic_loading");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
		
		driver.findElement(By.tagName("button")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
		WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(null));
				
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true)", ele);
		
		Actions actions = new Actions(driver);
	
		
//		wait.until(ExpectedConditions.invisibilityOfElementLocated(null));
		
//		driver.navigate().back();

	}

}

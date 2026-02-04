package understandingselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeForm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/automation-practice-form");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("firstName")).sendKeys("Reva");
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Test");
		
		driver.findElement(By.cssSelector("input[placeholder='name@example.com']")).sendKeys("test01@yopmail.com");
		driver.findElement(By.xpath("//label[text()='Female']")).click();
		
		driver.findElement(By.cssSelector("input[placeholder='Mobile Number']")).sendKeys("2345898765");
		
		Thread.sleep(5000);
		
		WebElement ele = driver.findElement(By.className("a"));
//	
		
		driver.quit();
		
		//driver.manage().timeouts().implicitlyWait("url");

	}

}

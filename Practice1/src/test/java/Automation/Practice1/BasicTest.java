package Automation.Practice1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;

public class BasicTest {

	WebDriver driver;
	
//	@BeforeClass
	public void setup() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
//	@Test
	public void verifyTitle() throws InterruptedException {
		driver.navigate().to("https://rahulshettyacademy.com/locatorspractice/");
		Thread.sleep(3000);
	}
	

	@AfterClass
	public void tearDown() {
		driver.quit();
		
	}
}

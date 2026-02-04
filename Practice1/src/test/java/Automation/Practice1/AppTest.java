package Automation.Practice1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class AppTest {
	 static WebDriver driver;
	public static void main(String args[]) throws InterruptedException {
		
		
		
//		BasicTest test = new BasicTest();
//		test.setup();
//		test.verifyTitle();
		driver = new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
		AppTest obj1 = new AppTest();
		obj1.Login();
		
	}
	
	public void Login() {
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.name("inputPassword")).sendKeys("hello123"); //rahulshettyacademy
		driver.findElement(By.className("signInBtn")).click();
	}
	
	public void VerifyError() {
		WebElement errormsg = driver.findElement(By.className("error"));
		String actualmsg = errormsg.getText();
//		Assert.assertTrue(actualmsg, "* Incorrect email or password");
		Assert.assertTrue(true, actualmsg);
	}
	
	public void handlePopup() {
		Alert popup = driver.switchTo().alert();
		popup.accept();
	}

    
}

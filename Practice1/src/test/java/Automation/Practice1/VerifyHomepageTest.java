package Automation.Practice1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class VerifyHomepageTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void verifyHomepageLoadsSuccessfully() {
        driver.get("https://www.scientific-exchange.com/");
        
        // Verify the page title
        String expectedTitle = "Scientific Exchange"; // Update with actual title
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "Homepage title mismatch!");
        
        // Check if page loaded successfully (basic validation)
        Assert.assertFalse(driver.getPageSource().contains("404"), "Page not loaded correctly (404 Error)!");
        Assert.assertFalse(driver.getPageSource().contains("Error"), "Page contains error messages!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}


package Automation.Practice1;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HealthAppTest {
	WebDriver driver;
	
	 public String getAttributeValue(WebElement searchBox, String str) {
			return driver.findElement((By) searchBox).getAttribute(str);
	    }

    public static void main(String[] args) {

        // 1️⃣ Setup browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        

        try {
            // 2️⃣ Navigate to URL
            driver.get("https://healthapp.yaksha.com/");

            // 3️⃣ Login
            driver.findElement(By.xpath("//input[@id='username_id']")).sendKeys("admin");
            driver.findElement(By.id("password")).sendKeys("pass123");
            driver.findElement(By.xpath("//button[@id='login']")).click();

            // 4️⃣ After login - get Title and URL
            System.out.println("Page Title: " + driver.getTitle());
            System.out.println("Page URL: " + driver.getCurrentUrl());

            // 5️⃣ Click on Patient toggle in left menu
            
            Thread.sleep(3000);
            WebElement patientToggle = driver.findElement(By.xpath("//li[position()=7]"));
            patientToggle.click();
            Thread.sleep(3000);
  //          driver.findElement(By.xpath("/html[1]/body[1]/my-app[1]/div[1]/div[1]/div[3]/div[1]/div[1]/ul[1]/li[7]/a[1]/span[3]")).click();

            // 6️⃣ Verify submodules displayed
            WebElement searchPatient = driver.findElement(By.xpath("(//a[@href='#/Patient/SearchPatient'])[2]"));
            WebElement registerPatient = driver.findElement(By.xpath("(//a[@href='#/Patient/RegisterPatient'])[2]"));
            if (searchPatient.isDisplayed() && registerPatient.isDisplayed()) {
                System.out.println("✅ Search Patient and Register Patient modules are visible");
            } else {
                System.out.println("❌ Submodules not visible");
            }

            // 7️⃣ Verify placeholder text
            WebElement searchBox = driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]"));
            String placeholder = searchBox.getAttribute("placeholder");
            if (placeholder.equals("Search (Minimum 3 Character)")) {
                System.out.println("✅ Placeholder text verified: " + placeholder);
            } else {
                System.out.println("❌ Placeholder mismatch: " + placeholder);
            }

            // 8️⃣ Click Register Patient module
            registerPatient.click();

            // 9️⃣ Click Camera icon
            WebElement cameraIcon = driver.findElement(By.xpath("//i[@class='fa fa-camera']"));
            cameraIcon.click();

            // 🔟 Click New Photo button
            WebElement newPhotoBtn = driver.findElement(By.xpath("//button[@class='btn blue btn-sm']"));
            newPhotoBtn.click();

            // 11️⃣ Verify Take Snapshot button
            WebElement snapshotBtn = driver.findElement(By.xpath("//button[@class='btn btn-info']"));
            if (snapshotBtn.isDisplayed()) {
                System.out.println("✅ Take Snapshot button is displayed");
            } else {
                System.out.println("❌ Take Snapshot button not found");
            }

            // 12️⃣ Close popup
            WebElement closePopup = driver.findElement(By.xpath("//button[contains( text(), 'Cancel')]"));
            closePopup.click();

            // 13️⃣ Click Basic Information tab
            WebElement basicInfoTab = driver.findElement(By.xpath("//a[normalize-space()='Basic Information']"));
            basicInfoTab.click();

            // 14️⃣ Click Register Patient button near camera
            WebElement registerBtn = driver.findElement(By.xpath("//input[@id='regPatientSubmitBtn']"));
            registerBtn.click();

            // 15️⃣ Verify error message for phone number field
            WebElement phoneError = driver.findElement(By.xpath("//span[normalize-space()='Primary Phone is required']"));
            String errorText = phoneError.getText();
            System.out.println("✅ Error message displayed: " + errorText);
            
            WebElement firstNameTextBox = driver.findElement(By.xpath("//input[@id='regPatFirstName']"));
            firstNameTextBox.sendKeys("Gauri");
            String Name = firstNameTextBox.getAttribute("value");
            System.out.println(Name);
            
            WebElement lastNameTextBox = driver.findElement(By.xpath("//input[@id='LastName']"));
            lastNameTextBox.sendKeys("Test");
            
            WebElement middleNameTextBox = driver.findElement(By.xpath("//input[@placeholder='Middle Name']"));
            
            WebElement phoneNumberTextBox = driver.findElement(By.xpath("//input[@id='PhoneNumber']"));
            phoneNumberTextBox.sendKeys("1234567890");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 16️⃣ Close browser
            driver.quit();
        }
    }
}


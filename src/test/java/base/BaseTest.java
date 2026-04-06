package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverFactory;
import org.testng.ITestResult;
import utils.ScreenshotUtil;
import org.testng.annotations.Parameters;
public class BaseTest {

    public WebDriver driver;



    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new org.openqa.selenium.chrome.ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new org.openqa.selenium.edge.EdgeDriver();
        }

        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        // If test fails → take screenshot
        if (result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtil.captureScreenshot(driver, result.getName());
        }

        driver.quit();
    }
}
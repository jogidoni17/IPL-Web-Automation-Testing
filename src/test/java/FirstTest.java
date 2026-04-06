import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.DriverFactory;

import base.BaseTest;

public class FirstTest extends BaseTest {

    @Test
    public void openWebsite() {

        driver.get("https://www.iplt20.com/");

        try {
            Thread.sleep(5000);
        } catch (Exception e) {}
    }
}
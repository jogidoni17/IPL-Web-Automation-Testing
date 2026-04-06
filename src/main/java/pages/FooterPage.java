package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class FooterPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public FooterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Scroll to footer
    public void scrollToFooter() {

        WebElement body = driver.findElement(By.tagName("body"));

        for (int i = 0; i < 6 ; i++) {
            body.sendKeys(Keys.END);
            try {
                Thread.sleep(100);
            } catch (Exception e) {}
        }
    }

    // Get footer text
    public String getFooterText() {

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.tagName("footer"), "TEAM"));

        return driver.findElement(By.tagName("footer")).getText();
    }

    public void scrollToTop() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollTo(0, 0);");
        try {
            Thread.sleep(800); // just to see
        } catch (Exception e) {}
    }
}
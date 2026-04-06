package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class ScrollUtil {

    public static void scrollUntilTextVisible(WebDriver driver, String tagName, String text) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        while (true) {
            try {
                List<WebElement> elements = driver.findElements(By.tagName(tagName));

                for (WebElement el : elements) {
                    if (el.isDisplayed() &&
                            el.getText().toLowerCase().contains(text.toLowerCase())) {

                        System.out.println("Element found: " + el.getText());
                        return; // STOP scrolling
                    }
                }

                // scroll slowly (human-like)
                js.executeScript("window.scrollBy(0, 200);");
                Thread.sleep(400);

            } catch (Exception e) {
                // ignore temporary errors
            }
        }
    }
}
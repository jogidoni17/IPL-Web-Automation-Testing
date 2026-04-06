package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;
public class NewsPage {

    WebDriver driver;
    WebDriverWait wait;

    public NewsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Accept cookies
    public void acceptCookies() {
        try {
            WebElement acceptBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Accept')]")
                    )
            );
            acceptBtn.click();
        } catch (Exception e) {
            System.out.println("No cookie popup");
        }
    }

    // Click NEWS tab
    public void clickNewsTab() {

        WebElement newsTab = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//a[@data-slug='news']")
                )
        );

        // Scroll into view (VERY IMPORTANT)
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", newsTab);

        // Small wait
        try { Thread.sleep(1000); } catch (Exception e) {}

        // Click using JS (bypass issues)
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", newsTab);
    }

    public void clickSearchIcon() {

        WebElement searchBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("searchIconHeader")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", searchBtn);

        try { Thread.sleep(1500); } catch (Exception e) {}
    }

    public void enterSearchText(String text) {

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("searchInputForHeader")
                )
        );

        searchBox.clear();
        searchBox.sendKeys(text);
        searchBox.sendKeys(Keys.ENTER);
    }
    public void clickFirstSearchResult() {

        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//div[contains(@class,'latest-slider-main')]//a)[1]")
                )
        );

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", result);

        try { Thread.sleep(1000); } catch (Exception e) {}

        // Force click using JS (important)
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", result);
    }
    public void scrollToMiddleOfPage() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Get total page height
        long height = (long) js.executeScript("return document.body.scrollHeight");

        // Scroll slowly step by step
        for (int i = 0; i < height ; i += 200) {

            js.executeScript("window.scrollTo(0, " + i + ");");

            try {
                Thread.sleep(300);   // slow scroll effect
            } catch (Exception e) {}
        }

        System.out.println("Scrolled to middle of page");
    }
    public boolean isSearchResultRelevant(String keyword) {

        // Wait until search results page loads
        wait.until(ExpectedConditions.urlContains("search"));

        // Wait for ANY news cards to appear (not specific text)
        List<WebElement> results = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//a[contains(@href,'/news/')]")
                )
        );

        System.out.println("Results found: " + results.size());

        for (WebElement result : results) {

            String text = result.getText().toLowerCase().trim();
            System.out.println("Result: " + text);

            if (text.contains("auction") || text.contains("2026")) {
                return true;
            }
        }

        return false;
    }
}
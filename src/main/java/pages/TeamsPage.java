package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.time.Duration;
import org.openqa.selenium.interactions.Actions;
public class TeamsPage {

    WebDriver driver;
    WebDriverWait wait;

    public TeamsPage(WebDriver driver) {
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

    // Click Teams tab
    public void clickTeamsTab() throws Exception{
        WebElement teamsTab = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("TEAMS"))
        );
        Thread.sleep(9000);
        teamsTab.click();
    }
    public List<WebElement> getAllTeams() {

        // Just wait for ANY team card to appear
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(@class,'w-100')]")
        ));

        return driver.findElements(By.xpath("//a[contains(@class,'w-100')]"));
    }
    public String getTeamName(WebElement team) {
        return team.getAttribute("data-team_name");
    }
    public boolean isLogoDisplayed(WebElement team) {
        return team.findElement(By.tagName("img")).isDisplayed();
    }


    public String getTrophyTextOnHover(WebElement team) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // ✅ Scroll element into center of screen
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", team);

        try {
            Thread.sleep(500); // small wait after scroll
        } catch (Exception e) {}

        Actions actions = new Actions(driver);

        // Hover on team
        actions.moveToElement(team).perform();

        try {
            Thread.sleep(1000); // wait for hover effect
        } catch (Exception e) {}

        // Get visible text after hover
        return team.getText();
    }
}
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class PointsPage {

    WebDriver driver;
    WebDriverWait wait;

    public PointsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickPointsTable() {
        WebElement pointsTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("POINTS TABLE")
                )
        );
        pointsTab.click();
    }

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
    public String getTopTeamName() {

        WebElement team = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//h2[contains(@class,'ih-pt-cont')])[1]")
                )
        );

        return team.getText();
    }
    public String getTopTeamMatchesPlayed() {

        WebElement matches = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//table//tr)[2]//td[3]")
                )
        );

        return matches.getText();
    }

    public String getTopTeamPoints() {

        WebElement points = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//table//tr)[2]//td[last()-1]")
                )
        );

        return points.getText();
    }
}
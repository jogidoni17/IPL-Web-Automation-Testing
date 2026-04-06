package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.TeamsPage;
import org.openqa.selenium.WebElement;
import java.util.List;
import utils.TestData;
import utils.TestData;
import org.testng.Assert;

public class TeamsTest extends BaseTest {

    @Test
    public void openTeamsPage() throws Exception {

        // Step 1: Open IPL site
        driver.get("https://www.iplt20.com/");

        // Step 2: Create page object
        TeamsPage teamsPage = new TeamsPage(driver);

        // Step 3: Accept cookies (important)


        // Step 4: Click Teams tab
        teamsPage.clickTeamsTab();
        teamsPage.acceptCookies();
        Thread.sleep(3000);

        String[] expectedTeams = TestData.getTeamNames();

        List<WebElement> teams = teamsPage.getAllTeams();

        System.out.println("Teams count: " + teams.size());

        for (WebElement team : teams) {

            String actualName = teamsPage.getTeamName(team);

            System.out.println("Actual: " + actualName);

            boolean found = false;

            for (String expected : expectedTeams) {
                if (actualName.equals(expected)) {
                    found = true;
                    break;
                }
            }

            Assert.assertTrue(found, "Unexpected team: " + actualName);
            Assert.assertTrue(
                    teamsPage.isLogoDisplayed(team),
                    "Logo not displayed for: " + actualName
            );

            String trophyText = teamsPage.getTrophyTextOnHover(team);

            System.out.println("Trophy Text: " + trophyText);

            Assert.assertTrue(
                    trophyText.length() > 0,
                    "No trophy info for: " + actualName
            );
        }
    }
}
package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.PointsPage;
import org.testng.Assert;
import utils.TestData;
public class PointsTest extends BaseTest {

    @Test
    public void openPointsTable() throws Exception {

        // Step 1: Open website
        driver.get("https://www.iplt20.com/");

        // Step 2: Create page object
        PointsPage pointsPage = new PointsPage(driver);

        // Step 3: Click Points Table
        pointsPage.clickPointsTable();
        pointsPage.acceptCookies();

        Thread.sleep(3000); // just to see page opened
        String topTeam = pointsPage.getTopTeamName();

        System.out.println("Rank 1 Team: " + topTeam);


        String matches = pointsPage.getTopTeamMatchesPlayed();
        System.out.println("Matches: " + matches);

        String points = pointsPage.getTopTeamPoints();
        System.out.println("Points: " + points);
        Assert.assertEquals(topTeam, TestData.getTopTeamName());
        Assert.assertEquals(matches, TestData.getTopTeamMatches());
        Assert.assertEquals(points, TestData.getTopTeamPoints());
    }

}
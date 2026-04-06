package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.FooterPage;
import pages.TeamsPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import pages.NewsPage;
import utils.TestData;
import org.testng.Assert;

import java.util.List;

public class FlowTest extends BaseTest {

    @Test
    public void completeFlow() throws Exception {

        // Step 1: Open website
        driver.get("https://www.iplt20.com/");

        // Step 2: Footer actions
        FooterPage footerPage = new FooterPage(driver);
        TeamsPage teamsPage = new TeamsPage(driver);
        footerPage.scrollToFooter();   // scroll down

        footerPage.scrollToTop();      // scroll up

        // Step 3: Teams actions

        teamsPage.clickTeamsTab();
        teamsPage.acceptCookies();
        Thread.sleep(3000);

        List<WebElement> teams = teamsPage.getAllTeams();

        System.out.println("Teams count: " + teams.size());

        // Step 4: Hover all teams
        for (WebElement team : teams) {

            // scroll + hover handled inside method
            String text = teamsPage.getTrophyTextOnHover(team);

            System.out.println("Hover text: " + text);
        }
        // Step 5: Points Table actions

        pages.PointsPage pointsPage = new pages.PointsPage(driver);

        pointsPage.clickPointsTable();
        Thread.sleep(3000);

        String topTeam = pointsPage.getTopTeamName();
        String matches = pointsPage.getTopTeamMatchesPlayed();
        String points = pointsPage.getTopTeamPoints();

        System.out.println("Top Team: " + topTeam);
        System.out.println("Matches: " + matches);
        System.out.println("Points: " + points);

// Assertions (Data Driven)
       Assert.assertEquals(topTeam, TestData.getTopTeamName());
       Assert.assertEquals(matches, TestData.getTopTeamMatches());
        Assert.assertEquals(points,TestData.getTopTeamPoints());

        NewsPage newsPage = new NewsPage(driver);

        newsPage.clickNewsTab();
        System.out.println("Navigated to News section");

        Thread.sleep(3000);
        newsPage.clickSearchIcon();
        Thread.sleep(2000);

        newsPage.enterSearchText("Auction 2026");

        Thread.sleep(3000);

        boolean isRelevant = newsPage.isSearchResultRelevant("Auction 2026");
        Assert.assertTrue(isRelevant, "No relevant Auction 2026 article found");

        newsPage.clickFirstSearchResult();   // your working method
        Thread.sleep(3000);

        newsPage.scrollToMiddleOfPage();// smooth scroll

        System.out.println("News search flow completed successfully");
    }
}
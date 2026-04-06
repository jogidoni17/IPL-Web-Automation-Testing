package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.NewsPage;
import org.testng.Assert;
public class SearchTest extends BaseTest {

    @Test
    public void openNewsSection() throws Exception {

        // Step 1: Open website
        driver.get("https://www.iplt20.com/");

        // Step 2: Create page object
        NewsPage newsPage = new NewsPage(driver);

        // Step 3: Accept cookies


        // Step 4: Navigate to News
        newsPage.clickNewsTab();
        newsPage.acceptCookies();
        Thread.sleep(3000);

        System.out.println("Navigated to News section");

        newsPage.clickSearchIcon();

        Thread.sleep(2000);

        newsPage.enterSearchText("Auction 2026");

        Thread.sleep(3000);
        boolean isRelevant = newsPage.isSearchResultRelevant("Auction 2026");
        Assert.assertTrue(isRelevant, "No relevant Auction 2026 article found");
        newsPage.clickFirstSearchResult();

        Thread.sleep(3000);
        // wait for article page

        newsPage.scrollToMiddleOfPage();
        Thread.sleep(3000);

    }
}
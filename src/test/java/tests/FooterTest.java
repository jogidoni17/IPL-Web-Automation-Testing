package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FooterPage;

public class FooterTest extends BaseTest {

    @Test
    public void verifyFooterLinks() {

        driver.get("https://www.iplt20.com/");

        FooterPage footerPage = new FooterPage(driver);

        // Scroll
        footerPage.scrollToFooter();

        // Get footer data
        String footerText = footerPage.getFooterText();

        System.out.println(footerText);

        // Assertions
        Assert.assertTrue(footerText.contains("TEAM"));
        Assert.assertTrue(footerText.contains("ABOUT"));
        Assert.assertTrue(footerText.contains("GUIDELINES"));
        Assert.assertTrue(footerText.contains("CONTACT"));
    }
}
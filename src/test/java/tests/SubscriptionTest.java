package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class SubscriptionTest extends BaseTest {

    @Test(description = "Test Case 10: Verify Subscription in home page")
    public void verifySubscriptionInHomePage() {
        HomePage homePage = new HomePage(driver);

        // 2. Navigate to url 'http://automationexercise.com'
        homePage.open();

        // 3. Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible");

        // 4. Scroll down to footer
        homePage.scrollDownToFooter();

        // 5. Verify text 'SUBSCRIPTION'
        Assert.assertTrue(homePage.isSubscriptionVisible(), "'SUBSCRIPTION' is not visible");

        // 6. Enter email address in input and click arrow button
        homePage.subscribe("asmaa" + System.currentTimeMillis() + "@gmail.com");

        // 7. Verify success message 'You have been successfully subscribed!' is visible
        Assert.assertTrue(homePage.isSubscribedSuccessMessageVisible(),
                "'You have been successfully subscribed!' is not visible");
    }
}

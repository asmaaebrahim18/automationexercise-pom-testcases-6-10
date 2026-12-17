package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.TestCasesPage;

public class TestCasesPageTest extends BaseTest {

    @Test(description = "Test Case 7: Verify Test Cases Page")
    public void verifyTestCasesPage() {
        HomePage homePage = new HomePage(driver);
        TestCasesPage testCasesPage = new TestCasesPage(driver);

        // 2. Navigate to url 'http://automationexercise.com'
        homePage.open();

        // 3. Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible");

        // 4. Click on 'Test Cases' button
        homePage.clickTestCases();

        // 5. Verify user is navigated to test cases page successfully
        Assert.assertTrue(testCasesPage.isTestCasesPageVisible(),
                "Not navigated to the test cases page, current url: " + testCasesPage.getCurrentUrl());
    }
}

package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ContactUsTest extends BaseTest {

    @Test(description = "Test Case 6: Contact Us Form")
    public void contactUsForm() throws IOException {
        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = new ContactUsPage(driver);

        // 2. Navigate to url 'http://automationexercise.com'
        homePage.open();

        // 3. Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible");

        // 4. Click on 'Contact Us' button
        homePage.clickContactUs();

        // 5. Verify 'GET IN TOUCH' is visible
        Assert.assertTrue(contactUsPage.isGetInTouchVisible(), "'GET IN TOUCH' is not visible");

        // 6. Enter name, email, subject and message
        contactUsPage.fillContactForm("Asmaa", "asmaa" + System.currentTimeMillis() + "@gmail.com",
                "Automation test", "This message was sent by a Selenium POM test.");

        // 7. Upload file (a small text file is created for the test, so it works on any computer)
        Path fileToUpload = Files.createTempFile("contact-us-upload", ".txt");
        Files.writeString(fileToUpload, "Test file uploaded by Selenium");
        contactUsPage.uploadFile(fileToUpload.toAbsolutePath().toString());

        // 8. Click 'Submit' button
        contactUsPage.clickSubmit();

        // 9. Click OK button
        contactUsPage.clickOkOnAlert();

        // 10. Verify success message 'Success! Your details have been submitted successfully.' is visible
        Assert.assertEquals(contactUsPage.getSuccessMessage(),
                "Success! Your details have been submitted successfully.",
                "Success message is wrong or not visible");

        // 11. Click 'Home' button and verify that landed to home page successfully
        contactUsPage.clickHome();
        Assert.assertTrue(homePage.isHomePageVisible(), "Did not land on the home page after clicking 'Home'");
    }
}

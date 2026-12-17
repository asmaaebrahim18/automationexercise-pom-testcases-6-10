package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage {

    // ---------- locators ----------
    private final By getInTouchHeader = By.xpath("//h2[text()='Get In Touch']");
    private final By nameField = By.cssSelector("input[data-qa='name']");
    private final By emailField = By.cssSelector("input[data-qa='email']");
    private final By subjectField = By.cssSelector("input[data-qa='subject']");
    private final By messageField = By.cssSelector("textarea[data-qa='message']");
    private final By uploadFileInput = By.cssSelector("input[name='upload_file']");
    private final By submitButton = By.cssSelector("input[data-qa='submit-button']");
    private final By successMessage = By.cssSelector("div.status.alert-success");
    private final By homeButton = By.cssSelector("a.btn-success[href='/']");

    // ---------- constructor ----------
    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    // ---------- actions ----------
    public boolean isGetInTouchVisible() {
        return isDisplayed(getInTouchHeader);
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        sendKeys(nameField, name);
        sendKeys(emailField, email);
        sendKeys(subjectField, subject);
        sendKeys(messageField, message);
    }

    public void uploadFile(String absoluteFilePath) {
        uploadFile(uploadFileInput, absoluteFilePath);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    // the "Press OK to proceed!" confirm box after Submit
    public void clickOkOnAlert() {
        acceptAlert();
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public void clickHome() {
        click(homeButton);
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final String URL = "https://automationexercise.com";

    // ---------- locators ----------
    // header menu
    private final By productsLink = By.cssSelector("a[href='/products']");
    private final By testCasesLink = By.cssSelector("header a[href='/test_cases']");
    private final By contactUsLink = By.cssSelector("a[href='/contact_us']");

    // footer subscription
    private final By subscriptionHeader = By.xpath("//h2[text()='Subscription']");
    private final By subscriptionEmailField = By.id("susbscribe_email");   // the site spells the id this way
    private final By subscribeArrowButton = By.id("subscribe");
    private final By subscribedSuccessMessage = By.xpath("//div[contains(text(),'You have been successfully subscribed!')]");

    // ---------- constructor ----------
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ---------- actions ----------
    // Step 2 of every test case: Navigate to url 'http://automationexercise.com'
    public void open() {
        driver.get(URL);
    }

    public boolean isHomePageVisible() {
        return driver.getTitle().equals("Automation Exercise");
    }

    public void clickProducts() {
        click(productsLink);
    }

    public void clickTestCases() {
        click(testCasesLink);
    }

    public void clickContactUs() {
        click(contactUsLink);
    }

    // ---------- footer: subscription ----------
    public void scrollDownToFooter() {
        scrollToBottom();
    }

    public boolean isSubscriptionVisible() {
        return isDisplayed(subscriptionHeader);
    }

    public void subscribe(String email) {
        sendKeys(subscriptionEmailField, email);
        click(subscribeArrowButton);
    }

    public boolean isSubscribedSuccessMessageVisible() {
        return isDisplayed(subscribedSuccessMessage);
    }
}

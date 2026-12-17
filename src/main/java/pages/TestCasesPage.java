package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasesPage extends BasePage {

    // ---------- locators ----------
    private final By testCasesHeader = By.xpath("//h2/b[text()='Test Cases']");

    // ---------- constructor ----------
    public TestCasesPage(WebDriver driver) {
        super(driver);
    }

    // ---------- actions ----------
    // the page counts as opened when the URL is /test_cases and its header is visible
    public boolean isTestCasesPageVisible() {
        return getCurrentUrl().contains("/test_cases") && isDisplayed(testCasesHeader);
    }
}

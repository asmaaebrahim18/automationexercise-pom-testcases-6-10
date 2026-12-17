package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

// Base page: the parent class of every page.
// It holds the driver and the common actions that all pages share (click, sendKeys, hover, scroll, waits...).
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------- waits ----------

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // ---------- main actions ----------

    // 1. Click
    protected void click(By locator) {
        scrollTo(locator);
        waitForClickable(locator).click();
    }

    // 2. Send keys (clears the field first)
    protected void sendKeys(By locator, String text) {
        scrollTo(locator);
        WebElement field = waitForVisibility(locator);
        field.clear();
        field.sendKeys(text);
    }

    // 3. Scroll down to an element
    protected void scrollTo(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    // Scroll down to the bottom of the page (footer)
    protected void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // Upload a file: a file input takes the file's full path through sendKeys (no clear())
    protected void uploadFile(By fileInputLocator, String absoluteFilePath) {
        driver.findElement(fileInputLocator).sendKeys(absoluteFilePath);
    }

    // Wait for a JavaScript alert/confirm and click its OK button
    protected void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    // ---------- reading the page ----------

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // the texts of all the elements that match a locator (e.g. all product names)
    protected List<String> getTexts(By locator) {
        List<String> texts = new ArrayList<>();
        for (WebElement element : driver.findElements(locator)) {
            texts.add(element.getText().trim());
        }
        return texts;
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    // returns false instead of throwing an exception, so tests can assert on it
    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}

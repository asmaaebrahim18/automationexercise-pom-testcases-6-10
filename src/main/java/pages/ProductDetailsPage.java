package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    // ---------- locators ----------
    // all the details are inside the "product-information" box
    private final By productName = By.cssSelector(".product-information h2");
    private final By category = By.xpath("//div[@class='product-information']/p[contains(text(),'Category')]");
    private final By price = By.cssSelector(".product-information span span");
    private final By availability = By.xpath("//div[@class='product-information']//b[text()='Availability:']/..");
    private final By condition = By.xpath("//div[@class='product-information']//b[text()='Condition:']/..");
    private final By brand = By.xpath("//div[@class='product-information']//b[text()='Brand:']/..");

    // ---------- constructor ----------
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    // ---------- actions ----------
    public boolean isProductDetailPageOpened() {
        return getCurrentUrl().contains("/product_details/") && isDisplayed(productName);
    }

    public boolean isProductNameVisible() {
        return isDisplayed(productName);
    }

    public boolean isCategoryVisible() {
        return isDisplayed(category);
    }

    public boolean isPriceVisible() {
        return isDisplayed(price);
    }

    public boolean isAvailabilityVisible() {
        return isDisplayed(availability);
    }

    public boolean isConditionVisible() {
        return isDisplayed(condition);
    }

    public boolean isBrandVisible() {
        return isDisplayed(brand);
    }

    // e.g. "Blue Top - Category: Women > Tops - Rs. 500"
    public String getSummary() {
        return getText(productName) + " - " + getText(category) + " - " + getText(price);
    }
}

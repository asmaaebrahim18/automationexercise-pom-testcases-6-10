package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class ProductsPage extends BasePage {

    // ---------- locators ----------
    private final By allProductsHeader = By.xpath("//h2[text()='All Products']");
    private final By searchedProductsHeader = By.xpath("//h2[text()='Searched Products']");
    private final By productCards = By.cssSelector(".features_items .product-image-wrapper");
    private final By productNames = By.cssSelector(".features_items .productinfo p");
    private final By firstViewProductLink = By.xpath("(//a[contains(@href,'/product_details/')])[1]");
    private final By searchField = By.id("search_product");
    private final By searchButton = By.id("submit_search");

    // ---------- constructor ----------
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    // ---------- actions ----------
    public boolean isAllProductsPageVisible() {
        return getCurrentUrl().contains("/products") && isDisplayed(allProductsHeader);
    }

    public int getProductsCount() {
        waitForVisibility(productCards);
        return driver.findElements(productCards).size();
    }

    public void clickViewFirstProduct() {
        click(firstViewProductLink);
    }

    public void searchFor(String productName) {
        sendKeys(searchField, productName);
        click(searchButton);
    }

    public boolean isSearchedProductsVisible() {
        return isDisplayed(searchedProductsHeader);
    }

    public List<String> getProductNames() {
        waitForVisibility(productNames);
        return getTexts(productNames);
    }
}

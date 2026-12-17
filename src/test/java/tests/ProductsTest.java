package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

import java.util.List;

public class ProductsTest extends BaseTest {

    @Test(description = "Test Case 8: Verify All Products and product detail page")
    public void verifyAllProductsAndProductDetailPage() {
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

        // 2. Navigate to url 'http://automationexercise.com'
        homePage.open();

        // 3. Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible");

        // 4. Click on 'Products' button
        homePage.clickProducts();

        // 5. Verify user is navigated to ALL PRODUCTS page successfully
        Assert.assertTrue(productsPage.isAllProductsPageVisible(), "Not navigated to the ALL PRODUCTS page");

        // 6. The products list is visible
        int productsCount = productsPage.getProductsCount();
        System.out.println("Products on the page: " + productsCount);
        Assert.assertTrue(productsCount > 0, "The products list is empty");

        // 7. Click on 'View Product' of first product
        productsPage.clickViewFirstProduct();

        // 8. User is landed to product detail page
        Assert.assertTrue(productDetailsPage.isProductDetailPageOpened(), "Product detail page did not open");

        // 9. Verify that detail is visible: product name, category, price, availability, condition, brand
        // SoftAssert checks all six and reports every missing detail at once
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(productDetailsPage.isProductNameVisible(), "Product name is not visible");
        softAssert.assertTrue(productDetailsPage.isCategoryVisible(), "Category is not visible");
        softAssert.assertTrue(productDetailsPage.isPriceVisible(), "Price is not visible");
        softAssert.assertTrue(productDetailsPage.isAvailabilityVisible(), "Availability is not visible");
        softAssert.assertTrue(productDetailsPage.isConditionVisible(), "Condition is not visible");
        softAssert.assertTrue(productDetailsPage.isBrandVisible(), "Brand is not visible");
        softAssert.assertAll();

        System.out.println("Product: " + productDetailsPage.getSummary());
    }

    @Test(description = "Test Case 9: Search Product")
    public void searchProduct() {
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        String searchTerm = "Jeans";

        // 2. Navigate to url 'http://automationexercise.com'
        homePage.open();

        // 3. Verify that home page is visible successfully
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible");

        // 4. Click on 'Products' button
        homePage.clickProducts();

        // 5. Verify user is navigated to ALL PRODUCTS page successfully
        Assert.assertTrue(productsPage.isAllProductsPageVisible(), "Not navigated to the ALL PRODUCTS page");

        // 6. Enter product name in search input and click search button
        productsPage.searchFor(searchTerm);

        // 7. Verify 'SEARCHED PRODUCTS' is visible
        Assert.assertTrue(productsPage.isSearchedProductsVisible(), "'SEARCHED PRODUCTS' is not visible");

        // 8. Verify all the products related to search are visible
        List<String> results = productsPage.getProductNames();
        System.out.println("Search results for '" + searchTerm + "': " + results);
        Assert.assertFalse(results.isEmpty(), "No products were found for '" + searchTerm + "'");

        // every result must be related to the search term; SoftAssert reports every wrong result, not just the first
        SoftAssert softAssert = new SoftAssert();
        for (String productName : results) {
            softAssert.assertTrue(productName.toLowerCase().contains(searchTerm.toLowerCase()),
                    "'" + productName + "' is not related to '" + searchTerm + "'");
        }
        softAssert.assertAll();
    }
}

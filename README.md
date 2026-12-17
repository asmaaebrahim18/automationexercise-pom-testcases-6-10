# Session 10 – Test Cases 6 to 10 with the Page Object Model

Selenium WebDriver + TestNG automation of test cases 6–10 from the
[Automation Exercise test cases page](https://automationexercise.com/test_cases), using the **Page Object Model**
and assertions.

## Structure

```
src/main/java/pages        -> page classes (locators + actions)
    BasePage               -> parent page: click, sendKeys, scroll, scroll to bottom,
                              upload file, accept alert, waits
    HomePage               -> header menu + footer subscription
    ContactUsPage, TestCasesPage, ProductsPage, ProductDetailsPage
src/test/java/tests        -> test classes (steps + assertions only)
    BaseTest               -> opens one browser per test class (@BeforeClass), quits it after (@AfterClass)
    ContactUsTest          -> Test Case 6
    TestCasesPageTest      -> Test Case 7
    ProductsTest           -> Test Cases 8 and 9
    SubscriptionTest       -> Test Case 10
src/testng.xml             -> the TestNG suite
```

## Test cases

| Test | What is verified |
|------|------------------|
| TC 6 – Contact Us Form | 'GET IN TOUCH', file upload, OK on the confirm box, success message, back to the home page |
| TC 7 – Test Cases Page | navigated to the test cases page |
| TC 8 – All Products & product detail | ALL PRODUCTS page, products list not empty, product detail page shows name, category, price, availability, condition and brand (SoftAssert: all six checked in one run) |
| TC 9 – Search Product | 'SEARCHED PRODUCTS', results not empty, every result is related to the search term (SoftAssert) |
| TC 10 – Subscription | 'SUBSCRIPTION' in the footer, 'You have been successfully subscribed!' |

Every test opens the home page itself as its step 2, so the tests are independent of each other.

## Automation concepts used

**Page Object Model (POM)**
- `BasePage` as the parent of all pages: shared driver, waits and actions
- one class per page (`HomePage`, `ContactUsPage`, `TestCasesPage`, `ProductsPage`, `ProductDetailsPage`) with `private final By` locators, a constructor calling `super(driver)`, and action methods
- `BaseTest` as the parent of all test classes; test classes hold only steps and assertions (no locators)

**Selenium WebDriver**
- `FirefoxDriver` with `FirefoxOptions` preferences (Google ad servers redirected to localhost so ads never block clicks)
- locators: `By.id`, `By.cssSelector`, `By.xpath` (`text()`, `contains()`, index `(...)[1]`, parent axis `/..`)
- explicit waits: `WebDriverWait` + `ExpectedConditions` (visibility, clickable, `alertIsPresent`)
- **file upload**: `sendKeys()` with the file's absolute path on a file input
- **JavaScript alerts**: waiting for the confirm box and clicking OK with `accept()`
- `JavascriptExecutor`: scroll an element into view, and scroll to the bottom of the page (footer)
- `findElements()` to read lists (all products / all search results) and `getCurrentUrl()` to verify navigation

**TestNG**
- one test class per feature, each `@Test` with a `description` naming its test case
- `@BeforeClass` / `@AfterClass`: one browser per test class; every test opens the home page itself (step 2), so tests stay independent
- `Assert` for single checks with clear failure messages
- `SoftAssert` + `assertAll()` where there are several checks: all six product details (TC8) and every search result (TC9) are reported in one run
- `testng.xml` suite (in `src/`), also run by Maven Surefire with `mvn test`

**Java**
- OOP: inheritance (`extends`), constructors, `super`, access modifiers, `final` constants
- `java.nio.file.Files`: the test creates its own temporary file to upload, so it runs on any computer
- collections (`List`, `ArrayList`), `String.toLowerCase()` / `contains()` to check search results

**Test design**
- each test follows the official steps of its test case (step numbers in comments)
- verifying navigation (URL + page header), messages, and content (product details, search results related to the search term)

## Run

Open the project in IntelliJ IDEA as a Maven project, then right-click `src/testng.xml` → Run, or run `mvn test`.
Requires Java 21+ and Firefox. Google ad servers are redirected to localhost, so ads never cover the page.

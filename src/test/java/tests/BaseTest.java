package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

// Test base: the parent class of every test class.
// It opens ONE browser per test class (@BeforeClass) and closes it after the class (@AfterClass),
// so the ordered @Test steps of a class (like SignupTest) can continue in the same browser.
// Each test opens the home page itself as its first step (homePage.open()).
public class BaseTest {

    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        // Block Google ads: their ad servers are sent to "localhost", so ads never load
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("network.dns.localDomains",
                "pagead2.googlesyndication.com,"
                        + "tpc.googlesyndication.com,"
                        + "googleads.g.doubleclick.net,"
                        + "securepubads.g.doubleclick.net,"
                        + "www.googletagservices.com,"
                        + "adservice.google.com,"
                        + "fundingchoicesmessages.google.com,"
                        + "ep1.adtrafficquality.google,"
                        + "ep2.adtrafficquality.google");

        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

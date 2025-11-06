package learnJava;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class GoogleSearchTest {
    private WebDriver driver;
    private static ExtentReports extent;
    private static ExtentTest test;
    private static ExtentHtmlReporter htmlReporter;

    @BeforeClass
    public void setUp() {
        htmlReporter = new ExtentHtmlReporter("GoogleSearchTestReport.html");
        htmlReporter.config().setDocumentTitle("Google Search Test Report");
        htmlReporter.config().setReportName("BDD Search Test");
        htmlReporter.config().setTheme(Theme.STANDARD);
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        test = extent.createTest("Google Search for BDD");
        driver = new ChromeDriver();
        test.info("Chrome browser launched");
    }

    @Test
    public void testGoogleSearchBDD() {
        driver.get("https://www.google.com");
        test.info("Navigated to Google homepage");
        WebElement searchBox = driver.findElement(By.name("q"));
        test.info("Located search box");
        searchBox.sendKeys("BDD");
        test.pass("Entered 'BDD' in the search box");
        // Optionally, submit the search: searchBox.submit();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            test.info("Browser closed");
        }
        extent.flush();
    }
}
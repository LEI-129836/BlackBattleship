package iscteiul.ista.blackbattleship;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPageTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void search() {
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.searchButton)).click();

        wait.until(ExpectedConditions.visibilityOf(mainPage.searchField)).sendKeys("Selenium");
        wait.until(ExpectedConditions.attributeToBe(mainPage.searchField, "value", "Selenium"));

        wait.until(ExpectedConditions.elementToBeClickable(mainPage.fullSearchButton)).click();

        wait.until(ExpectedConditions.urlContains("q=Selenium"));
        wait.until(ExpectedConditions.visibilityOf(mainPage.searchField));
        assertEquals("Selenium", mainPage.searchField.getAttribute("value"));
    }

    @Test
    public void toolsMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.toolsMenu)).click();

        wait.until(ExpectedConditions.visibilityOf(mainPage.menuPopup));
        assertTrue(mainPage.menuPopup.isDisplayed());
    }

    @Test
    public void navigationToAllTools() {
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.seeDeveloperToolsButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.findYourToolsButton)).click();

        wait.until(ExpectedConditions.urlContains("/products/"));
        wait.until(ExpectedConditions.visibilityOf(mainPage.pageHeading));
        assertTrue(mainPage.pageHeading.isDisplayed());
        assertEquals("All Developer Tools and Products by JetBrains", driver.getTitle());
    }
}

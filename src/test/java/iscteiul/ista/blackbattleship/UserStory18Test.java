package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US18 — Consultar classificações e ranking global.
 *
 * @author Francisco Silva (129868)
 */
public class UserStory18Test {

    private WebDriver driver;
    private UserStory18 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory18(driver);
        page.open();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Consultar a classificação diária. */
    @Test
    public void dailyLeaderboard() {
        page.openDailyLeaderboard();
        assertTrue(page.isLeaderboardVisible());
    }

    /** Consultar o ranking global RANKA. */
    @Test
    public void globalRanking() {
        page.openGlobalRanking();
        assertEquals("RANKA", page.getHeading());
    }
}

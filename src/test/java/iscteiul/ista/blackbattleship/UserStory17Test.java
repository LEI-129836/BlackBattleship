package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US17 — Abandonar partida ou jogar novamente.
 *
 * @author Francisco Silva (129868)
 */
public class UserStory17Test {

    private WebDriver driver;
    private UserStory17 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory17(driver);
        page.open();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Desistir de uma partida contra o robot e jogar novamente. */
    @Test
    public void abortGameAndPlayAgain() {
        page.playVsRobot("Player129868");
        assertTrue(page.isGameInProgress());

        page.abortGame();
        page.playVsRobot("Player129868");
        assertTrue(page.isGameInProgress());
    }
}

package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US19 — Consultar torneios diários e campeonatos.
 *
 * @author Francisco Silva (129868)
 */
public class UserStory19Test {

    private WebDriver driver;
    private UserStory19 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory19(driver);
        page.open();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Consultar o torneio diário, as partidas e os participantes. */
    @Test
    public void dailyTournament() {
        page.openDailyTournament();
        assertTrue(page.getTournamentName().startsWith("Battleships"));

        page.openMatches();
        assertTrue(page.getUrl().contains("tab=matches"));

        page.openParticipants();
        assertTrue(page.getUrl().contains("tab=participants"));
    }
}

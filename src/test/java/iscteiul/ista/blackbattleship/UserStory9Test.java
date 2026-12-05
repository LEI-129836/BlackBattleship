package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US9 — Jogar online contra adversário aleatório.
 *
 * @author Daniel Silva (129859)
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 page;

    /** Abre o Chrome e a página do Battleship antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory9(driver);
        page.open();
    }

    /** Fecha o Chrome (sai da fila de emparelhamento). */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** "Play online" põe o jogador à procura de um adversário aleatório. */
    @Test
    public void playOnlineStartsMatchmaking() {
        page.playOnline("Daniel129859");
        assertTrue(page.isMatchmakingStarted(),
                "O site devia começar a procurar um adversário");
    }
}

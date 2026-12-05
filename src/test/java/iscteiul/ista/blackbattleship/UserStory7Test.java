package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US7 — Criar link de convite para amigo.
 *
 * @author Daniel Silva (129859)
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 page;

    /** Abre o Chrome e a página do Battleship antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory7(driver);
        page.open();
    }

    /** Fecha o Chrome depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** "Play with a friend" gera um link de convite para a sala privada. */
    @Test
    public void createInviteLink() {
        page.playWithFriend("Daniel129859");

        String link = page.getInviteLink();
        assertTrue(link.startsWith("https://papergames.io/en/r/"),
                "O link de convite devia apontar para uma sala: " + link);
        assertTrue(page.getCurrentUrl().contains("/r/"),
                "O jogador devia estar dentro da sala privada");
    }
}

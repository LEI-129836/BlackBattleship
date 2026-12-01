package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para a User Story 2 (US2) — Consultar regras e instruções do jogo.
 *
 * <p>Valida que a página principal do jogo Batalha Naval no PaperGames.io apresenta
 * o título principal, a secção de regras do jogo e as subsecções de presentes (Gifts)
 * e armas especiais (Weapons).</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStory2;

    /**
     * Inicializa o ChromeDriver, maximiza a janela e instancia o Page Object {@link UserStory2}.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        userStory2 = new UserStory2(driver);
    }

    /**
     * Encerra a sessão do navegador após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa a consulta das regras e instruções na página principal do Battleship.
     *
     * @throws InterruptedException se a espera entre interações for interrompida
     */
    @Test
    public void testConsultRulesAndInstructions() throws InterruptedException {
        userStory2.openPage();
        Thread.sleep(1000);
        userStory2.acceptCookiesIfPresent();
        Thread.sleep(500);

        assertTrue(userStory2.getMainHeadingText().contains("Battleship"),
                "O título principal deve mencionar Battleship.");

        userStory2.scrollToRulesSection();
        Thread.sleep(1000);

        assertTrue(userStory2.isRulesSectionDisplayed(),
                "A secção de regras do jogo deve estar visível.");
        assertTrue(userStory2.isGiftsSectionDisplayed(),
                "A subsecção de presentes (Gifts) deve estar visível.");
        assertTrue(userStory2.isWeaponsSectionDisplayed(),
                "A subsecção de armas especiais (Weapons) deve estar visível.");
    }
}

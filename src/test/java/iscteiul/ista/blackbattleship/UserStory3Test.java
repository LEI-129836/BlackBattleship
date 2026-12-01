package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para a User Story 3 (US3) — Alterar o idioma da interface.
 *
 * <p>Valida que o utilizador consegue abrir o painel de definições (Settings),
 * selecionar o idioma Português e verificar que o URL e o título principal
 * passam a apresentar a versão portuguesa.</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3;

    /**
     * Inicializa o ChromeDriver, maximiza a janela e instancia o Page Object {@link UserStory3}.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        userStory3 = new UserStory3(driver);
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
     * Testa a alteração do idioma da interface de Inglês para Português.
     *
     * @throws InterruptedException se a espera entre interações for interrompida
     */
    @Test
    public void testChangeLanguageToPortuguese() throws InterruptedException {
        userStory3.openPage();
        Thread.sleep(1000);
        userStory3.acceptCookiesIfPresent();
        Thread.sleep(500);

        userStory3.openSettings();
        Thread.sleep(800);
        userStory3.selectPortugueseLanguage();
        Thread.sleep(1500);

        assertTrue(userStory3.getCurrentUrl().contains("/pt-br/"),
                "O URL deve ser atualizado para a versão portuguesa (/pt-br/).");
        assertFalse(userStory3.getMainHeadingText().isEmpty(),
                "O título principal da página em português deve estar visível.");
    }
}

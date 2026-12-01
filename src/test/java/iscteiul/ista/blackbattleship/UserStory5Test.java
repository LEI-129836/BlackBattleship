package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Page Test Class para a User Story 5 (US5) — Alternar tema visual (Dark Mode).
 *
 * <p>Valida que o utilizador consegue abrir o painel de definições (Settings),
 * alternar o modo escuro (Dark Mode) e confirmar que a classe CSS do {@code body}
 * e o estado do interruptor refletem a alteração.</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 userStory5;

    /**
     * Inicializa o ChromeDriver, maximiza a janela e instancia o Page Object {@link UserStory5}.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        userStory5 = new UserStory5(driver);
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
     * Testa a desativação e reativação do modo escuro (Dark Mode) nas definições.
     *
     * @throws InterruptedException se a espera entre interações for interrompida
     */
    @Test
    public void testToggleDarkMode() throws InterruptedException {
        userStory5.openPage();
        Thread.sleep(1000);
        userStory5.acceptCookiesIfPresent();
        Thread.sleep(500);

        boolean initialDarkMode = userStory5.isDarkModeEnabled();

        userStory5.openSettings();
        Thread.sleep(800);
        userStory5.toggleDarkMode();
        Thread.sleep(800);

        boolean toggledDarkMode = userStory5.isDarkModeEnabled();
        assertNotEquals(initialDarkMode, toggledDarkMode,
                "O estado do modo escuro deve mudar após clicar no interruptor.");
        assertEquals(toggledDarkMode, userStory5.isDarkModeSwitchChecked(),
                "O interruptor deve refletir o novo estado do modo escuro.");

        userStory5.toggleDarkMode();
        Thread.sleep(800);

        assertEquals(initialDarkMode, userStory5.isDarkModeEnabled(),
                "O modo escuro deve regressar ao estado inicial após clicar novamente.");
    }
}

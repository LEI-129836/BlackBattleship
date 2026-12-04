package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para a User Story 1 (US1) — Definir nickname de jogador.
 *
 * <p>Valida que o utilizador consegue abrir o jogo Batalha Naval no PaperGames.io,
 * introduzir um nickname válido e entrar na sala de jogo com o seu nickname visível.</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1;

    /**
     * Inicializa o ChromeDriver, maximiza a janela e instancia o Page Object {@link UserStory1}.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        userStory1 = new UserStory1(driver);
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
     * Testa a definição do nickname "Player129822" ao iniciar uma partida contra o robot.
     *
     * @throws InterruptedException se a espera entre interações for interrompida
     */
    @Test
    public void testDefineNickname() throws InterruptedException {
        String nickname = "Player129822";

        userStory1.openPage();
        Thread.sleep(1000);
        userStory1.acceptCookiesIfPresent();
        Thread.sleep(500);

        userStory1.clickPlayVsRobot();
        Thread.sleep(1000);
        userStory1.enterNickname(nickname);
        Thread.sleep(800);
        userStory1.confirmNickname();
        Thread.sleep(1500);

        assertTrue(userStory1.getCurrentUrl().contains("/r/"),
                "O URL deve redirecionar para uma sala de jogo (/r/).");
        assertTrue(userStory1.isNicknameDisplayed(nickname),
                "O nickname definido deve aparecer visível na página da partida.");
    }
}

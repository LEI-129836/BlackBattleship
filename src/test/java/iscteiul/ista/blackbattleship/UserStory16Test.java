package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US16 — Enviar mensagens de chat na partida.
 *
 * @author Daniel Silva (129859)
 */
public class UserStory16Test {

    private WebDriver driver;
    private UserStory16 page;

    /** Abre o Chrome e cria uma sala privada antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory16(driver);
        page.open();
        page.playWithFriend("Daniel129859");
    }

    /** Fecha o Chrome depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** A mensagem enviada aparece no chat da sala e a caixa de texto fica vazia. */
    @Test
    public void sendChatMessage() {
        String message = "Ola, sou o 129859!";
        page.sendMessage(message);

        assertTrue(page.isMessageShown(message));
        assertTrue(page.isInputEmpty());
    }
}

package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da User Story 6. */
public class UserStory6Test {
    private WebDriver driver;
    private UserStory6 page;

    /** Abre uma sessão independente no Chrome. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory6(driver);
        page.open();
    }

    /** Verifica o comportamento esperado através da interface. */
    @Test
    void userStoryTest6() {
        page.startRobot();
        assertTrue(page.robotGameVisible(), "A partida contra o robot deve estar visível");
    }

    /** Fecha o navegador mesmo quando o teste falha. */
    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}

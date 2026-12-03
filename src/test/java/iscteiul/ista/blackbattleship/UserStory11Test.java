package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da User Story 11. */
public class UserStory11Test {
    private WebDriver driver;
    private UserStory11 page;

    /** Abre uma sessão independente no Chrome. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory11(driver);
        page.open();
    }

    /** Verifica o comportamento esperado através da interface. */
    @Test
    void userStoryTest11() {
        page.startRobot();
        assertTrue(page.fireAndVerify(), "A célula deve mostrar acerto ou falha");
    }

    /** Fecha o navegador mesmo quando o teste falha. */
    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}

package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da User Story 10. */
public class UserStory10Test {
    private WebDriver driver;
    private UserStory10 page;

    /** Abre uma sessão independente no Chrome. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory10(driver);
        page.open();
    }

    /** Verifica o comportamento esperado através da interface. */
    @Test
    void userStoryTest10() {
        page.startRobot();
        int expected = Integer.getInteger("bb.expectedFleet", 0);
        assertEquals(17, page.fleetSize(17),"A frota deve estar posicionada automaticamente");;
    }

    /** Fecha o navegador mesmo quando o teste falha. */
    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}

package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

/** Teste de aceitação da User Story 4. */
public class UserStory4Test {
    private WebDriver driver;
    private UserStory4 page;

    /** Abre uma sessão independente no Chrome. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory4(driver);
        page.open();
    }

    /** Verifica o comportamento esperado através da interface. */
    @Test
    void userStoryTest4() {
        page.openSettings();
        boolean initial = page.musicEnabled();
        page.toggleMusic();
        assertNotEquals(initial, page.musicEnabled());
        page.toggleMusic();
        assertEquals(initial, page.musicEnabled());
    }

    /** Fecha o navegador mesmo quando o teste falha. */
    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}

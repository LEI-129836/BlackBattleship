package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US20 — Criar um torneio privado.
 *
 * @author Francisco Silva (129868)
 */
public class UserStory20Test {

    private WebDriver driver;
    private UserStory20 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory20(driver);
        page.open();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Preencher o formulário de um torneio privado (sem o criar). */
    @Test
    public void createPrivateTournament() {
        page.fillTournament("Torneio ES 129868");
        assertTrue(page.canCreate());
    }
}

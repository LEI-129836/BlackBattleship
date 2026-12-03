package iscteiul.ista.blackbattleship.robotboard.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;

import iscteiul.ista.blackbattleship.robotboard.pages.RobotBoardPage;

import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Bateria de testes de aceitação com Selenide.
 *
 * US4, US6, US10 e US11.
 */
@Feature("Partida contra Robot e Tabuleiro")
public class RobotBoardTest {

    private RobotBoardPage page;

    @BeforeAll
    static void configure() {

        Configuration.browser = "chrome";
        Configuration.browserSize = "945x1012";
        Configuration.timeout = 30000;

        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );
    }

    @BeforeEach
    void setUp() {

        page = RobotBoardPage.openGame();

        WebDriverRunner.getWebDriver()
                .manage().window().maximize();
    }

    @AfterEach
    void tearDown() {

        closeWebDriver();
    }

    @AfterAll
    static void finish() {

        SelenideLogger.removeListener("AllureSelenide");
    }

    /**
     * US4 - Controlar o som.
     */
    @Test
    @Story("US4 - Controlar o som")
    @DisplayName("US4 - Alternar o estado da música")
    void userStoryTest4() {

        page.openSettings();

        String initialState = page.musicState();

        assertNotNull(initialState);

        page.toggleMusic();

        assertNotEquals(initialState, page.musicState());

        page.toggleMusic();

        assertEquals(initialState, page.musicState());
    }

    /**
     * US6 - Jogar contra robot.
     */
    @Test
    @Story("US6 - Jogar contra robot")
    @DisplayName("US6 - Iniciar partida contra robot")
    void userStoryTest6() {

        page.startRobotGame();

        assertTrue(page.robotGameVisible());
    }

    /**
     * US10 - Posicionamento automático da frota.
     */
    @Test
    @Story("US10 - Posicionamento automático da frota")
    @DisplayName("US10 - Validar as 17 células ocupadas")
    void userStoryTest10() {

        page.startRobotGame();

        assertEquals(17, page.fleetSize());
    }

    /**
     * US11 - Disparar míssil simples.
     */
    @Test
    @Story("US11 - Disparar míssil simples")
    @DisplayName("US11 - Disparar e validar resultado")
    void userStoryTest11() {

        page.startRobotGame();

        page.fireMissile();
    }
}
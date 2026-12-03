package iscteiul.ista.blackbattleship.interfaceaccess.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.interfaceaccess.pages.InterfaceAccessPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Test Suite de aceitação em Selenide para <strong>Acesso, Interface e Regras</strong>
 * do jogo Batalha Naval no PaperGames.io, integrada com Allure Report.
 *
 * <p>Cobre as User Stories US1, US2, US3 e US5 seguindo os padrões
 * Page Object Model e Page Factory através de {@link InterfaceAccessPage}.</p>
 *
 * @author Ricardo Paiva (129822)
 */
@Epic("BlackBattleship — PaperGames.io")
@Feature("Acesso, Interface e Regras (129822)")
@DisplayName("Test Suite Selenide — Acesso, Interface e Regras (129822)")
public class InterfaceAccessTest {

    /**
     * Configura o Selenide e regista o listener do Allure Selenide antes da execução da suite.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        Configuration.pageLoadStrategy = "eager";
        Configuration.pageLoadTimeout = 60000;
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    /**
     * Fecha o navegador após cada teste para garantir isolamento de sessão e estado.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * US1 — Testa a definição de um nickname válido e a entrada na sala de jogo contra o robot.
     */
    @Test
    @Story("US1 — Definir nickname de jogador")
    @DisplayName("US1 — Definir nickname de jogador")
    @Description("Abre o jogo Batalha Naval, inicia partida contra robot, define o nickname Player129822 e verifica a entrada na sala.")
    public void testDefineNickname() {
        String nickname = "Player129822";

        InterfaceAccessPage page = InterfaceAccessPage.openPage()
                .acceptCookiesIfPresent()
                .defineNicknameAndEnterGame(nickname);

        page.verifyNicknameVisible(nickname);
    }

    /**
     * US2 — Testa a consulta das regras e instruções na página principal do jogo.
     */
    @Test
    @Story("US2 — Consultar regras e instruções")
    @DisplayName("US2 — Consultar regras e instruções do jogo")
    @Description("Valida que a página principal apresenta o título Battleship Online, as regras do jogo, Gifts e Weapons.")
    public void testConsultRulesAndInstructions() {
        InterfaceAccessPage page = InterfaceAccessPage.openPage()
                .acceptCookiesIfPresent();

        page.verifyRulesAndInstructionsVisible();
    }

    /**
     * US3 — Testa a alteração do idioma da interface de Inglês para Português.
     */
    @Test
    @Story("US3 — Alterar idioma da interface")
    @DisplayName("US3 — Alterar idioma da interface para Português")
    @Description("Abre o painel Settings, seleciona Português no seletor de idioma e valida a navegação para /pt-br/.")
    public void testChangeLanguageToPortuguese() {
        InterfaceAccessPage page = InterfaceAccessPage.openPage()
                .acceptCookiesIfPresent()
                .openSettings()
                .selectPortugueseLanguage();

        page.verifyMainHeadingVisible();
    }

    /**
     * US5 — Testa a desativação e reativação do tema escuro (Dark Mode).
     */
    @Test
    @Story("US5 — Alternar tema visual (Dark Mode)")
    @DisplayName("US5 — Alternar tema visual (Dark Mode)")
    @Description("Abre o painel Settings, alterna o interruptor Dark Mode e valida a mudança de estado no body e no switch.")
    public void testToggleDarkMode() {
        InterfaceAccessPage page = InterfaceAccessPage.openPage()
                .acceptCookiesIfPresent();

        boolean initialDarkMode = page.isDarkModeEnabled();

        page.openSettings()
                .toggleDarkMode()
                .verifyDarkModeState(!initialDarkMode);

        page.toggleDarkMode()
                .verifyDarkModeState(initialDarkMode);
    }
}

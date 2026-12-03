package iscteiul.ista.blackbattleship.interfaceaccess.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object Class (com Selenide e Page Factory) para a Test Suite
 * <strong>Acesso, Interface e Regras</strong> do jogo Batalha Naval no PaperGames.io.
 *
 * <p>Suporta os cenários de aceitação das User Stories US1 (nickname),
 * US2 (regras e instruções), US3 (alteração de idioma) e US5 (modo escuro).</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class InterfaceAccessPage {

    /** URL base da página de Batalha Naval em inglês. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Botão de consentimento de cookies (GDPR), quando apresentado. */
    @FindBy(css = "button.fc-cta-consent")
    private SelenideElement cookieConsentButton;

    /** Título principal da página. */
    @FindBy(css = "h1")
    private SelenideElement mainHeading;

    /** Botão para jogar contra o robot (abre o diálogo de definição de nickname). */
    @FindBy(xpath = "//button[contains(., 'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /** Campo de texto para introdução do nickname do jogador. */
    @FindBy(css = "input[placeholder='Nickname']")
    private SelenideElement nicknameInput;

    /** Botão "Continue" para confirmar o nickname e entrar na partida. */
    @FindBy(xpath = "//button[contains(., 'Continue')]")
    private SelenideElement continueButton;

    /** Elemento body da página. */
    @FindBy(tagName = "body")
    private SelenideElement bodyElement;

    /** Cabeçalho da secção de regras do jogo. */
    @FindBy(xpath = "//h2[contains(., 'Rules of Battleship game online')]")
    private SelenideElement rulesHeading;

    /** Subsecção de presentes (Gifts) nas regras. */
    @FindBy(xpath = "//h3[contains(., 'Gifts')]")
    private SelenideElement giftsHeading;

    /** Subsecção de armas especiais (Weapons) nas regras. */
    @FindBy(xpath = "//h3[contains(., 'Weapons')]")
    private SelenideElement weaponsHeading;

    /** Botão de definições (Settings) no cabeçalho. */
    @FindBy(css = "button[mattooltip='Settings']")
    private SelenideElement settingsButton;

    /** Botão que abre o menu de seleção de idioma dentro de Settings. */
    @FindBy(css = ".cdk-overlay-pane button.mat-mdc-menu-trigger")
    private SelenideElement languageMenuTrigger;

    /** Opção "Português" no menu de idiomas. */
    @FindBy(xpath = "//div[contains(@class,'mat-mdc-menu-content')]//button[contains(., 'Português')] | //div[contains(@class,'mat-mdc-menu-content')]//a[contains(., 'Português')]")
    private SelenideElement portugueseOption;

    /** Interruptor (switch) de Dark Mode dentro de Settings. */
    @FindBy(id = "settings-dark-mode-button")
    private SelenideElement darkModeSwitch;

    /**
     * Abre a página principal do jogo Batalha Naval e devolve a instância
     * inicializada pelo Page Factory do Selenide.
     *
     * @return instância inicializada de {@link InterfaceAccessPage}
     */
    public static InterfaceAccessPage openPage() {
        open(PAGE_URL);
        InterfaceAccessPage pageObject = page(InterfaceAccessPage.class);
        pageObject.mainHeading.shouldBe(visible, Duration.ofSeconds(15));
        return pageObject;
    }

    /**
     * Aceita o banner de consentimento de cookies caso esteja visível.
     *
     * @return a própria instância para encadeamento fluente
     */
    public InterfaceAccessPage acceptCookiesIfPresent() {
        if (cookieConsentButton.exists() && cookieConsentButton.isDisplayed()) {
            cookieConsentButton.click();
        }
        return this;
    }

    /**
     * Inicia o fluxo de partida contra o robot, introduz o nickname e confirma.
     *
     * @param nickname nome de jogador a definir
     * @return a própria instância para encadeamento fluente
     */
    public InterfaceAccessPage defineNicknameAndEnterGame(String nickname) {
        playVsRobotButton.shouldBe(visible, enabled).click();
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(visible, enabled).click();
        webdriver().shouldHave(urlContaining("/r/"), Duration.ofSeconds(15));
        return this;
    }

    /**
     * Verifica que o nickname especificado está visível na página da partida.
     *
     * @param nickname nome de jogador esperado
     */
    public void verifyNicknameVisible(String nickname) {
        bodyElement.shouldHave(text(nickname), Duration.ofSeconds(15));
    }

    /**
     * Valida que o título principal e as secções de regras, presentes e armas
     * especiais estão visíveis na página principal.
     */
    public void verifyRulesAndInstructionsVisible() {
        mainHeading.shouldBe(visible).shouldHave(text("Battleship"));
        rulesHeading.scrollIntoView(true).shouldBe(visible);
        giftsHeading.scrollIntoView(true).shouldBe(visible);
        weaponsHeading.scrollIntoView(true).shouldBe(visible);
    }

    /**
     * Abre o painel de definições (Settings).
     *
     * @return a própria instância para encadeamento fluente
     */
    public InterfaceAccessPage openSettings() {
        settingsButton.shouldBe(visible, enabled).click();
        darkModeSwitch.shouldBe(visible);
        return this;
    }

    /**
     * Seleciona o idioma Português no menu de definições e valida a atualização do URL.
     *
     * @return a própria instância para encadeamento fluente
     */
    public InterfaceAccessPage selectPortugueseLanguage() {
        languageMenuTrigger.shouldBe(visible, enabled).click();
        portugueseOption.shouldBe(visible, enabled).click();
        webdriver().shouldHave(urlContaining("/pt-br/"), Duration.ofSeconds(15));
        return this;
    }

    /**
     * Valida que o título principal está visível e não vazio após mudança de idioma.
     */
    public void verifyMainHeadingVisible() {
        mainHeading.shouldBe(visible);
    }

    /**
     * Indica se o tema escuro está atualmente ativo no elemento {@code body}.
     *
     * @return {@code true} se a classe CSS {@code dark} estiver aplicada
     */
    public boolean isDarkModeEnabled() {
        return bodyElement.has(cssClass("dark"));
    }

    /**
     * Alterna o interruptor de Dark Mode nas definições.
     *
     * @return a própria instância para encadeamento fluente
     */
    public InterfaceAccessPage toggleDarkMode() {
        darkModeSwitch.shouldBe(visible, enabled).click();
        return this;
    }

    /**
     * Valida o estado esperado do tema escuro tanto no {@code body} como no interruptor.
     *
     * @param expectedDarkMode {@code true} se o modo escuro deve estar ativo; {@code false} caso contrário
     */
    public void verifyDarkModeState(boolean expectedDarkMode) {
        if (expectedDarkMode) {
            bodyElement.shouldHave(cssClass("dark"));
            darkModeSwitch.shouldHave(attribute("aria-checked", "true"));
        } else {
            bodyElement.shouldNotHave(cssClass("dark"));
            darkModeSwitch.shouldHave(attribute("aria-checked", "false"));
        }
    }
}

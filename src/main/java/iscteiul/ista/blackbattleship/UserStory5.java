package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class para a User Story 5 (US5) — Alternar o tema visual (Dark Mode)
 * no jogo Batalha Naval do PaperGames.io.
 *
 * <p>Encapsula os localizadores e interações para abrir o painel de definições
 * (Settings), alternar o interruptor de modo escuro e verificar o estado do tema
 * aplicado ao elemento {@code body}.</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory5 {

    /** URL base da página de Batalha Naval em inglês. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão de definições (Settings) no cabeçalho da aplicação. */
    @FindBy(css = "button[mattooltip='Settings']")
    private WebElement settingsButton;

    /** Interruptor (switch) do modo escuro no painel de definições. */
    @FindBy(id = "settings-dark-mode-button")
    private WebElement darkModeSwitch;

    /** Elemento body da página onde a classe CSS "dark" é aplicada. */
    @FindBy(tagName = "body")
    private WebElement bodyElement;

    /**
     * Constrói o Page Object da US5 e inicializa os elementos com PageFactory.
     *
     * @param driver instância do {@link WebDriver} utilizada no teste
     */
    public UserStory5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página principal do jogo Batalha Naval no PaperGames.io.
     */
    public void openPage() {
        driver.get(PAGE_URL);
        wait.until(ExpectedConditions.titleContains("Battleship"));
    }

    /**
     * Aceita o banner de consentimento de cookies, caso seja apresentado.
     */
    public void acceptCookiesIfPresent() {
        List<WebElement> consentButtons = driver.findElements(By.cssSelector("button.fc-cta-consent"));
        if (!consentButtons.isEmpty() && consentButtons.get(0).isDisplayed()) {
            consentButtons.get(0).click();
        }
    }

    /**
     * Abre o painel de definições (Settings).
     */
    public void openSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(settingsButton)).click();
        wait.until(ExpectedConditions.visibilityOf(darkModeSwitch));
    }

    /**
     * Alterna o interruptor do modo escuro (Dark Mode).
     */
    public void toggleDarkMode() {
        wait.until(ExpectedConditions.elementToBeClickable(darkModeSwitch)).click();
    }

    /**
     * Verifica se o tema escuro está atualmente ativo no elemento {@code body}.
     *
     * @return {@code true} se a classe CSS {@code dark} estiver aplicada ao {@code body}
     */
    public boolean isDarkModeEnabled() {
        String bodyClass = bodyElement.getAttribute("class");
        return bodyClass != null && bodyClass.contains("dark");
    }

    /**
     * Verifica o atributo {@code aria-checked} do interruptor de modo escuro.
     *
     * @return {@code true} se o interruptor indicar estado selecionado
     */
    public boolean isDarkModeSwitchChecked() {
        return "true".equals(darkModeSwitch.getAttribute("aria-checked"));
    }
}

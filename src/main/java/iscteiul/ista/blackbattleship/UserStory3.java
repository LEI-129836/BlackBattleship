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
 * Page Object Class para a User Story 3 (US3) — Alterar o idioma da interface
 * no jogo Batalha Naval do PaperGames.io.
 *
 * <p>Encapsula os localizadores e interações para abrir o painel de definições
 * (Settings), abrir o seletor de idioma e selecionar Português.</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory3 {

    /** URL base da página de Batalha Naval em inglês. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão de definições (Settings) no cabeçalho da aplicação. */
    @FindBy(css = "button[mattooltip='Settings']")
    private WebElement settingsButton;

    /** Botão que abre o menu suspenso de seleção de idioma no painel de definições. */
    @FindBy(css = ".cdk-overlay-pane button.mat-mdc-menu-trigger")
    private WebElement languageMenuTrigger;

    /** Opção de idioma Português no menu de idiomas. */
    @FindBy(xpath = "//div[contains(@class,'mat-mdc-menu-content')]//button[contains(., 'Português')] | //div[contains(@class,'mat-mdc-menu-content')]//a[contains(., 'Português')]")
    private WebElement portugueseOption;

    /** Título principal da página. */
    @FindBy(css = "h1")
    private WebElement mainHeading;

    /**
     * Constrói o Page Object da US3 e inicializa os elementos com PageFactory.
     *
     * @param driver instância do {@link WebDriver} utilizada no teste
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página principal do jogo Batalha Naval em inglês.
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
        wait.until(ExpectedConditions.visibilityOf(languageMenuTrigger));
    }

    /**
     * Abre o menu de idiomas nas definições e seleciona Português.
     */
    public void selectPortugueseLanguage() {
        wait.until(ExpectedConditions.elementToBeClickable(languageMenuTrigger)).click();
        wait.until(ExpectedConditions.elementToBeClickable(portugueseOption)).click();
        wait.until(ExpectedConditions.urlContains("/pt-br/"));
    }

    /**
     * Devolve o URL atual após a mudança de idioma.
     *
     * @return URL atual no navegador
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Obtém o texto do título principal ({@code h1}) atualizado.
     *
     * @return texto do título principal
     */
    public String getMainHeadingText() {
        return wait.until(ExpectedConditions.visibilityOf(mainHeading)).getText().trim();
    }
}

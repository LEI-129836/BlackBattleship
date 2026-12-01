package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class para a User Story 2 (US2) — Consultar regras e instruções
 * na página principal do jogo Batalha Naval no PaperGames.io.
 *
 * <p>Encapsula os localizadores e operações para consultar o título principal,
 * a secção de regras e as subsecções de presentes (Gifts) e armas especiais (Weapons).</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory2 {

    /** URL base da página de Batalha Naval em inglês. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Título principal da página de Batalha Naval. */
    @FindBy(css = "h1")
    private WebElement mainHeading;

    /** Cabeçalho da secção de regras do jogo. */
    @FindBy(xpath = "//h2[contains(., 'Rules of Battleship game online')]")
    private WebElement rulesHeading;

    /** Subsecção relativa aos presentes (Gifts) durante a partida. */
    @FindBy(xpath = "//h3[contains(., 'Gifts')]")
    private WebElement giftsHeading;

    /** Subsecção relativa às armas especiais (Weapons). */
    @FindBy(xpath = "//h3[contains(., 'Weapons')]")
    private WebElement weaponsHeading;

    /**
     * Constrói o Page Object da US2 e inicializa os elementos com PageFactory.
     *
     * @param driver instância do {@link WebDriver} utilizada no teste
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página principal do jogo Batalha Naval no PaperGames.io.
     */
    public void openPage() {
        driver.get(PAGE_URL);
        wait.until(ExpectedConditions.visibilityOf(mainHeading));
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
     * Obtém o texto do título principal ({@code h1}) da página.
     *
     * @return texto do título principal
     */
    public String getMainHeadingText() {
        return wait.until(ExpectedConditions.visibilityOf(mainHeading)).getText().trim();
    }

    /**
     * Faz scroll até à secção de regras do jogo.
     */
    public void scrollToRulesSection() {
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h2[contains(., 'Rules of Battleship game online')]")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", rulesHeading);
    }

    /**
     * Verifica se o cabeçalho da secção de regras está visível.
     *
     * @return {@code true} se a secção de regras estiver visível
     */
    public boolean isRulesSectionDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(rulesHeading)).isDisplayed();
    }

    /**
     * Verifica se a subsecção de presentes (Gifts) está visível.
     *
     * @return {@code true} se a subsecção Gifts estiver visível
     */
    public boolean isGiftsSectionDisplayed() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", giftsHeading);
        return wait.until(ExpectedConditions.visibilityOf(giftsHeading)).isDisplayed();
    }

    /**
     * Verifica se a subsecção de armas especiais (Weapons) está visível.
     *
     * @return {@code true} se a subsecção Weapons estiver visível
     */
    public boolean isWeaponsSectionDisplayed() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", weaponsHeading);
        return wait.until(ExpectedConditions.visibilityOf(weaponsHeading)).isDisplayed();
    }
}

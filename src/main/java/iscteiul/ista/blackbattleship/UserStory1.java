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
 * Page Object Class para a User Story 1 (US1) — Definir nickname de jogador
 * no jogo Batalha Naval do PaperGames.io.
 *
 * <p>Encapsula os localizadores CSS/XPath e as interações necessárias para
 * abrir a página principal, aceitar o aviso de consentimento, abrir o diálogo
 * de nickname e confirmar o nome do jogador.</p>
 *
 * @author Ricardo Paiva (129822)
 */
public class UserStory1 {

    /** URL base da página de Batalha Naval em inglês. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão para iniciar uma partida contra o robot (abre o diálogo de nickname). */
    @FindBy(xpath = "//button[contains(., 'Play vs robot')]")
    private WebElement playVsRobotButton;

    /** Campo de texto para introdução do nickname do jogador. */
    @FindBy(css = "input[placeholder='Nickname']")
    private WebElement nicknameInput;

    /** Botão para confirmar o nickname e prosseguir para a partida. */
    @FindBy(xpath = "//button[contains(., 'Continue')]")
    private WebElement continueButton;

    /**
     * Constrói o Page Object da US1 e inicializa os elementos com PageFactory.
     *
     * @param driver instância do {@link WebDriver} utilizada no teste
     */
    public UserStory1(WebDriver driver) {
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
     * Clica no botão "Play vs robot" para acionar o diálogo de definição de nickname.
     */
    public void clickPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * Introduz o nickname especificado no campo de texto do diálogo.
     *
     * @param nickname nome de jogador a definir
     */
    public void enterNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /**
     * Clica no botão "Continue" para confirmar o nickname e aguarda a entrada na sala de jogo.
     */
    public void confirmNickname() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        wait.until(ExpectedConditions.urlContains("/r/"));
    }

    /**
     * Verifica se o nickname definido aparece visível na página da partida.
     *
     * @param nickname nome de jogador esperado
     * @return {@code true} se o nickname estiver presente no texto visível da página
     */
    public boolean isNicknameDisplayed(String nickname) {
        return wait.until(d -> d.findElement(By.tagName("body")).getText().contains(nickname));
    }

    /**
     * Devolve o URL atual da página.
     *
     * @return URL atual no navegador
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

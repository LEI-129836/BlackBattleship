package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US9 — Jogar online contra adversário aleatório.
 *
 * <p>O jogador clica em "Play online with a random player" e o site começa a
 * procurar um adversário (emparelhamento automático).</p>
 *
 * @author Daniel Silva (129859)
 */
public class UserStory9 extends PaperGamesPage {

    private static final String HOME_URL = "https://papergames.io/en/battleship";

    /** Elementos que indicam que a procura de adversário começou. */
    private static final By MATCHMAKING = By.xpath(
            "//*[contains(.,'Searching') or contains(.,'Looking for') or contains(.,'Waiting')]"
                    + "[not(self::script)][not(self::style)][not(*)]"
                    + " | //button[contains(.,'Cancel') or contains(.,'Leave room')]");

    @FindBy(xpath = "//button[contains(.,'Play online with a random player')]")
    private WebElement playOnlineButton;

    @FindBy(css = "app-guest-registration-dialog input.input-xl")
    private WebElement nicknameInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit']")
    private WebElement continueButton;

    /**
     * Cria o Page Object e inicializa os elementos com a Page Factory.
     *
     * @param driver WebDriver a utilizar
     */
    public UserStory9(WebDriver driver) {
        super(driver);
    }

    /**
     * Clica em "Play online with a random player" e define o nickname, se pedido.
     *
     * @param nickname nickname do jogador
     */
    public void playOnline(String nickname) {
        click(playOnlineButton);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOf(nicknameInput));
            nicknameInput.clear();
            nicknameInput.sendKeys(nickname);
            click(continueButton);
        } catch (Exception nicknameJaDefinido) {
            // o nickname já tinha sido definido nesta sessão
        }
    }

    /**
     * @return {@code true} se a procura de adversário começou: o browser saiu da
     * página inicial para uma sala, ou aparece um aviso/botão de procura
     */
    public boolean isMatchmakingStarted() {
        return wait.until(d -> !d.getCurrentUrl().startsWith(HOME_URL)
                || d.findElements(MATCHMAKING).stream().anyMatch(WebElement::isDisplayed));
    }
}

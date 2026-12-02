package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US17 — Abandonar partida ou jogar novamente.
 *
 * @author Francisco Silva (129868)
 */
public class UserStory17 extends PaperGamesPage {

    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private WebElement playVsRobotButton;

    @FindBy(css = "input.input-xl")
    private WebElement nicknameInput;

    @FindBy(xpath = "//button[contains(.,'Continue')]")
    private WebElement continueButton;

    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    private WebElement abortGameButton;

    @FindBy(css = ".btn-danger")
    private WebElement confirmAbortButton;

    public UserStory17(WebDriver driver) {
        super(driver);
    }

    /**
     * Inicia uma partida contra o robot, definindo o nickname se for pedido.
     *
     * @param nickname nickname do jogador
     */
    public void playVsRobot(String nickname) {
        click(playVsRobotButton);
        try {
            wait.until(ExpectedConditions.visibilityOf(nicknameInput)).sendKeys(nickname);
            click(continueButton);
        } catch (Exception nicknameJaDefinido) {
            // o nickname já tinha sido definido nesta sessão
        }
    }

    /** Desiste da partida em curso e confirma a desistência. */
    public void abortGame() {
        click(abortGameButton);
        click(confirmAbortButton);
    }

    /** @return {@code true} se houver uma partida em curso (botão "Abort game" visível) */
    public boolean isGameInProgress() {
        return wait.until(ExpectedConditions.visibilityOf(abortGameButton)).isDisplayed();
    }
}

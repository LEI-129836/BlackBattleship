package iscteiul.ista.blackbattleship.competition.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.Wait;

/**
 * Página da partida contra o robot (US17).
 *
 * @author Francisco Silva (129868)
 */
public class GamePage {

    @FindBy(css = "input.input-xl")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//button[contains(.,'Continue')]")
    private SelenideElement continueButton;

    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    private SelenideElement abortGameButton;

    @FindBy(css = ".btn-danger")
    private SelenideElement confirmAbortButton;

    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /** Escreve o nickname, caso o site o peça (só acontece na primeira partida). */
    void setNicknameIfAsked(String nickname) {
        Wait().until(d -> nicknameInput.isDisplayed() || abortGameButton.isDisplayed());
        if (nicknameInput.isDisplayed()) {
            nicknameInput.setValue(nickname);
            continueButton.click();
        }
    }

    /** @return {@code true} se houver uma partida em curso (botão "Abort game" visível) */
    public boolean isGameInProgress() {
        return abortGameButton.shouldBe(visible).isDisplayed();
    }

    /** Desiste da partida em curso e confirma a desistência. */
    public void abortGame() {
        abortGameButton.click();
        confirmAbortButton.click();
    }

    /** Inicia uma nova partida contra o robot a partir do ecrã final. */
    public void playAgain(String nickname) {
        playVsRobotButton.click();
        setNicknameIfAsked(nickname);
    }
}

package iscteiul.ista.blackbattleship.multiplayer.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

/**
 * Diálogo "Who are you?" onde um jogador convidado escolhe o nickname.
 *
 * @author Daniel Silva (129859)
 */
public class NicknameDialog {

    @FindBy(css = "app-guest-registration-dialog input.input-xl")
    private SelenideElement nicknameInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit']")
    private SelenideElement continueButton;

    /**
     * Escreve o nickname, caso o site o peça (só acontece na primeira vez).
     *
     * @param nickname nickname do jogador
     */
    public void setNicknameIfAsked(String nickname) {
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(5)).setValue(nickname);
            continueButton.shouldBe(enabled).click();
        } catch (AssertionError nicknameJaDefinido) {
            // o site não pediu nickname
        }
    }
}

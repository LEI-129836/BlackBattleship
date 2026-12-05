package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US7 — Criar link de convite para amigo.
 *
 * <p>Na página do Battleship, o jogador clica em "Play with a friend", indica o
 * nickname (se o site o pedir) e é levado para uma sala privada onde aparece o
 * link de convite partilhável.</p>
 *
 * @author Daniel Silva (129859)
 */
public class UserStory7 extends PaperGamesPage {

    @FindBy(xpath = "//button[contains(.,'Play with a friend')]")
    private WebElement playWithFriendButton;

    @FindBy(css = "app-guest-registration-dialog input.input-xl")
    private WebElement nicknameInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit']")
    private WebElement continueButton;

    @FindBy(css = "app-invite-friend app-copy-text span")
    private WebElement inviteLink;

    /**
     * Cria o Page Object e inicializa os elementos com a Page Factory.
     *
     * @param driver WebDriver a utilizar
     */
    public UserStory7(WebDriver driver) {
        super(driver);
    }

    /**
     * Clica em "Play with a friend" e define o nickname, caso o site o peça.
     *
     * @param nickname nickname do jogador que cria a sala
     */
    public void playWithFriend(String nickname) {
        click(playWithFriendButton);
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
     * Devolve o link de convite mostrado na sala privada.
     *
     * <p>O link termina com o código secreto da sala (ex.: {@code .../r/AbCd123/984}).
     * Só aparece em texto se a janela for larga; em janelas estreitas o site
     * mostra apenas o botão "Invite a friend".</p>
     *
     * @return o link de convite
     */
    public String getInviteLink() {
        return wait.until(ExpectedConditions.visibilityOf(inviteLink)).getText().trim();
    }

    /** @return o URL atual do browser (a sala privada criada) */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

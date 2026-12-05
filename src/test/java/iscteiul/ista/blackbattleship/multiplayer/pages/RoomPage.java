package iscteiul.ista.blackbattleship.multiplayer.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Sala privada criada com "Play with a friend" (US7, US8 e US16).
 *
 * <p>Mostra o link de convite enquanto o amigo não entra e tem um chat lateral.</p>
 *
 * @author Daniel Silva (129859)
 */
public class RoomPage {

    @FindBy(css = "app-invite-friend app-copy-text span")
    private SelenideElement inviteLink;

    @FindBy(css = "app-invite-friend")
    private SelenideElement invitePanel;

    @FindBy(css = "app-chat textarea[formcontrolname='message']")
    private SelenideElement messageInput;

    @FindBy(css = "app-chat button[aria-label='Send message']")
    private SelenideElement sendButton;

    /**
     * Devolve o link de convite partilhável, que termina com o código secreto da
     * sala (só aparece em texto se a janela for larga).
     *
     * @return o link de convite
     */
    public String getInviteLink() {
        return inviteLink.shouldBe(visible).getText().trim();
    }

    /** @return o URL da sala */
    public String getUrl() {
        return url();
    }

    /**
     * US16 — Escreve uma mensagem no chat da sala e envia-a.
     *
     * @param message texto a enviar
     */
    public void sendMessage(String message) {
        messageInput.shouldBe(visible).setValue(message);
        // clique por JavaScript: um anúncio em vídeo pode tapar o botão de enviar
        sendButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
    }

    /**
     * @param message texto procurado
     * @return {@code true} se a mensagem aparecer como balão do jogador atual
     */
    public boolean isMessageShown(String message) {
        return $x("//app-chat//pg-chat-bubble//div[contains(@class,'is-current-player')]")
                .shouldHave(text(message))
                .isDisplayed();
    }

    /** @return {@code true} se a caixa de texto do chat ficou vazia */
    public boolean isMessageInputEmpty() {
        messageInput.shouldBe(empty);
        return true;
    }

    /**
     * US8 — Espera que o amigo entre na sala: o painel do link de convite desaparece.
     *
     * @return {@code true} se o painel de convite deixou de estar visível
     */
    public boolean isFriendJoined() {
        invitePanel.shouldNotBe(visible, Duration.ofSeconds(20));
        return true;
    }
}

package iscteiul.ista.blackbattleship.multiplayer.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Página inicial do Battleship no PaperGames.io.
 *
 * <p>Ponto de partida das US7, US9 e US16: abre o site, aceita as cookies e
 * devolve a página-objeto seguinte.</p>
 *
 * @author Daniel Silva (129859)
 */
public class HomePage {

    /** Endereço da página do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".fc-cta-consent")
    private SelenideElement acceptCookiesButton;

    @FindBy(xpath = "//button[contains(.,'Play with a friend')]")
    private SelenideElement playWithFriendButton;

    @FindBy(xpath = "//button[contains(.,'Play online with a random player')]")
    private SelenideElement playOnlineButton;

    /**
     * Abre a página inicial e aceita as cookies, se o aviso aparecer.
     *
     * @return a página inicial
     */
    public static HomePage openPage() {
        open(URL);
        HomePage home = page(HomePage.class);
        home.acceptCookies();
        return home;
    }

    private void acceptCookies() {
        try {
            acceptCookiesButton.shouldBe(visible, Duration.ofSeconds(10)).click();
        } catch (AssertionError semAvisoDeCookies) {
            // as cookies já tinham sido aceites
        }
    }

    /**
     * US7 — Clica em "Play with a friend" e cria uma sala privada.
     *
     * @param nickname nickname do jogador
     * @return a sala privada criada
     */
    public RoomPage playWithFriend(String nickname) {
        playWithFriendButton.shouldBe(visible).click();
        page(NicknameDialog.class).setNicknameIfAsked(nickname);
        return page(RoomPage.class);
    }

    /**
     * US9 — Clica em "Play online with a random player".
     *
     * @param nickname nickname do jogador
     * @return a página de emparelhamento
     */
    public OnlineMatchPage playOnline(String nickname) {
        playOnlineButton.shouldBe(visible).click();
        page(NicknameDialog.class).setNicknameIfAsked(nickname);
        return page(OnlineMatchPage.class);
    }
}

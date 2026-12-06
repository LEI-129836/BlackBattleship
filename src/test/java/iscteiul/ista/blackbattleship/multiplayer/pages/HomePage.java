package iscteiul.ista.blackbattleship.multiplayer.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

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
     * <p>Se a sala ficar a carregar (o link de convite não aparece em 15 s),
     * volta à página inicial e tenta outra vez, até 3 tentativas.</p>
     *
     * @param nickname nickname do jogador
     * @return a sala privada criada
     */
    public RoomPage playWithFriend(String nickname) {
        // Quando se criam salas novas quase seguidas (ex.: US7 e logo a seguir US8),
        // o site às vezes cria a sala mas fica a carregar para sempre. Nesse caso
        // volta-se à página inicial, espera-se um pouco e cria-se a sala outra vez.
        for (int tentativa = 1; ; tentativa++) {
            playWithFriendButton.shouldBe(visible).click();
            page(NicknameDialog.class).setNicknameIfAsked(nickname);
            try {
                $("app-invite-friend").shouldBe(visible, Duration.ofSeconds(15));
                return page(RoomPage.class);
            } catch (AssertionError salaNaoCarregou) {
                if (tentativa == 3) {
                    throw salaNaoCarregou;
                }
                sleep(5000);
                open(URL);
            }
        }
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

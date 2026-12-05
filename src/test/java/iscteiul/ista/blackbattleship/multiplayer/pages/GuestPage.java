package iscteiul.ista.blackbattleship.multiplayer.pages;

import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

/**
 * Jogador convidado da US8, num segundo browser.
 *
 * <p>Abre o link, aceita as cookies, confirma o código secreto do convite
 * ("Play") e escolhe o nickname. Usa um {@link SelenideDriver} próprio, para que o convidado tenha um perfil
 * de Chrome diferente do anfitrião (como se fosse outro computador).</p>
 *
 * @author Daniel Silva (129859)
 */
public class GuestPage {

    /** Qualquer um destes elementos indica que o convidado está dentro da sala. */
    private static final By ROOM = By.cssSelector("app-chat, #battleships");

    /** Campo "Secret code" do ecrã "X wants to play with you!". */
    private static final By SECRET_CODE = By.cssSelector("input[formcontrolname='secretCode']");

    private final SelenideDriver browser;

    /**
     * @param browser browser do jogador convidado
     */
    public GuestPage(SelenideDriver browser) {
        this.browser = browser;
    }

    /**
     * Abre o link de convite, aceita as cookies e escolhe o nickname, se pedido.
     *
     * @param inviteLink link recebido do anfitrião
     * @param nickname   nickname do convidado
     * @return esta página
     */
    public GuestPage joinByLink(String inviteLink, String nickname) {
        browser.open(inviteLink);
        acceptCookies(15);
        acceptInvitation(inviteLink);
        try {
            browser.$("app-guest-registration-dialog input.input-xl")
                    .shouldBe(visible, Duration.ofSeconds(10)).setValue(nickname);
            acceptCookies(2); // o aviso pode aparecer por cima do diálogo
            browser.$("app-guest-registration-dialog button[type='submit']")
                    .shouldBe(enabled).click();
        } catch (AssertionError nicknameJaDefinido) {
            // o site não pediu nickname
        }
        acceptCookies(2);
        return this;
    }

    /**
     * No ecrã "X wants to play with you!" confirma o código secreto (o número no
     * fim do link) e clica em "Play".
     */
    private void acceptInvitation(String inviteLink) {
        try {
            SelenideElement secret = browser.$(SECRET_CODE).shouldBe(visible, Duration.ofSeconds(10));
            if (secret.getValue() == null || secret.getValue().isEmpty()) {
                String[] parts = inviteLink.split("/");
                secret.setValue(parts[parts.length - 1]);
            }
            browser.$x("//form//button[normalize-space(.)='Play']").click();
        } catch (AssertionError semEcraDeConvite) {
            // o site entrou diretamente na sala
        }
    }

    private void acceptCookies(int seconds) {
        try {
            browser.$(".fc-cta-consent").shouldBe(visible, Duration.ofSeconds(seconds)).click();
            browser.$(".fc-cta-consent").shouldNotBe(visible, Duration.ofSeconds(5));
        } catch (AssertionError semAvisoDeCookies) {
            // o aviso de cookies não apareceu
        }
    }

    /** @return {@code true} se o convidado já passou o ecrã do código secreto e vê o chat ou o tabuleiro */
    public boolean isInRoom() {
        return browser.Wait().withTimeout(Duration.ofSeconds(25)).until(d ->
                d.findElements(SECRET_CODE).stream().noneMatch(WebElement::isDisplayed)
                        && d.findElements(ROOM).stream().anyMatch(WebElement::isDisplayed));
    }

    /** @return o URL atual do convidado */
    public String getUrl() {
        return browser.url();
    }
}

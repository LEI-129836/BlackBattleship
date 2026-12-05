package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US8 — Entrar por link de convite.
 *
 * <p>Representa o jogador convidado: abre o link recebido, aceita os cookies,
 * confirma o código secreto do convite ("Play"), indica o nickname (se o site o
 * pedir) e entra na mesma sala do jogador que o convidou.</p>
 *
 * @author Daniel Silva (129859)
 */
public class UserStory8 extends PaperGamesPage {

    private static final By COOKIES = By.cssSelector(".fc-cta-consent");

    /** Qualquer um destes elementos indica que o convidado está dentro da sala. */
    private static final By ROOM = By.cssSelector("app-chat, #battleships");

    /** Campo "Secret code" do ecrã "X wants to play with you!". */
    private static final By SECRET_CODE = By.cssSelector("input[formcontrolname='secretCode']");

    /** Botão "Play" do ecrã "X wants to play with you!". */
    private static final By PLAY = By.xpath("//form//button[normalize-space(.)='Play']");

    @FindBy(css = "app-guest-registration-dialog input.input-xl")
    private WebElement nicknameInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit']")
    private WebElement continueButton;

    /**
     * Cria o Page Object e inicializa os elementos com a Page Factory.
     *
     * @param driver WebDriver do jogador convidado
     */
    public UserStory8(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre o link de convite, aceita os cookies, clica em "Play" no ecrã do
     * convite e define o nickname, se pedido.
     *
     * @param inviteLink link recebido do outro jogador (com o código secreto no fim)
     * @param nickname   nickname do jogador convidado
     */
    public void joinByLink(String inviteLink, String nickname) {
        driver.get(inviteLink);
        acceptCookies(15);
        acceptInvitation(inviteLink);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOf(nicknameInput));
            nicknameInput.clear();
            nicknameInput.sendKeys(nickname);
            acceptCookies(2); // o aviso pode aparecer por cima do diálogo
            click(continueButton);
        } catch (Exception nicknameJaDefinido) {
            // o site não pediu nickname
        }
        acceptCookies(2);
    }

    /**
     * No ecrã "X wants to play with you!" confirma o código secreto (o número no
     * fim do link) e clica em "Play".
     *
     * @param inviteLink link de convite, com o código secreto no fim
     */
    private void acceptInvitation(String inviteLink) {
        try {
            WebElement secret = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(SECRET_CODE));
            if (secret.getDomProperty("value").isEmpty()) {
                String[] parts = inviteLink.split("/");
                secret.sendKeys(parts[parts.length - 1]);
            }
            click(driver.findElement(PLAY));
        } catch (Exception semEcraDeConvite) {
            // o site entrou diretamente na sala
        }
    }

    /**
     * Clica em "Consent" no aviso de cookies, se aparecer dentro do tempo indicado.
     *
     * @param seconds tempo máximo de espera pelo aviso
     */
    private void acceptCookies(int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.elementToBeClickable(COOKIES))
                    .click();
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.invisibilityOfElementLocated(COOKIES));
        } catch (Exception semBanner) {
            // o aviso de cookies não apareceu
        }
    }

    /**
     * @return {@code true} se o convidado estiver dentro da sala: já não vê o
     * ecrã do código secreto e vê o chat ou o tabuleiro
     */
    public boolean isInRoom() {
        return new WebDriverWait(driver, Duration.ofSeconds(25)).until(d ->
                d.findElements(SECRET_CODE).stream().noneMatch(WebElement::isDisplayed)
                        && d.findElements(ROOM).stream().anyMatch(WebElement::isDisplayed));
    }

    /** @return o URL atual do browser do convidado */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US16 — Enviar mensagens de chat na partida.
 *
 * <p>Reaproveita a sala privada da US7 ("Play with a friend") e usa o chat
 * lateral da sala para enviar uma mensagem.</p>
 *
 * @author Daniel Silva (129859)
 */
public class UserStory16 extends UserStory7 {

    @FindBy(css = "app-chat textarea[formcontrolname='message']")
    private WebElement messageInput;

    @FindBy(css = "app-chat button[aria-label='Send message']")
    private WebElement sendButton;

    /**
     * Cria o Page Object e inicializa os elementos com a Page Factory.
     *
     * @param driver WebDriver a utilizar
     */
    public UserStory16(WebDriver driver) {
        super(driver);
    }

    /**
     * Escreve uma mensagem no chat da sala e envia-a.
     *
     * @param message texto a enviar
     */
    public void sendMessage(String message) {
        // sem clicar na caixa: um anúncio em vídeo pode tapar o chat, e o sendKeys
        // dá o foco à caixa sozinho
        wait.until(ExpectedConditions.visibilityOf(messageInput)).sendKeys(message);
        // clique por JavaScript: o anúncio também pode tapar o botão de enviar
        wait.until(ExpectedConditions.elementToBeClickable(sendButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sendButton);
    }

    /**
     * @param message texto procurado
     * @return {@code true} se a mensagem aparecer como balão do jogador atual
     */
    public boolean isMessageShown(String message) {
        By bubble = By.xpath("//app-chat//pg-chat-bubble//div[contains(@class,'is-current-player')]"
                + "[contains(normalize-space(.),'" + message + "')]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(bubble)).isDisplayed();
    }

    /** @return {@code true} se a caixa de texto ficou vazia depois do envio */
    public boolean isInputEmpty() {
        return messageInput.getDomProperty("value").isEmpty();
    }
}

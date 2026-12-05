package iscteiul.ista.blackbattleship.multiplayer.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Procura de adversário aleatório depois de "Play online" (US9).
 *
 * @author Daniel Silva (129859)
 */
public class OnlineMatchPage {

    /** Elementos que indicam que a procura de adversário começou. */
    private static final By MATCHMAKING = By.xpath(
            "//*[contains(.,'Searching') or contains(.,'Looking for') or contains(.,'Waiting')]"
                    + "[not(self::script)][not(self::style)][not(*)]"
                    + " | //button[contains(.,'Cancel') or contains(.,'Leave room')]");

    /**
     * @return {@code true} se o site começou a procurar adversário: saiu da página
     * inicial para uma sala, ou mostra um aviso/botão de procura
     */
    public boolean isMatchmakingStarted() {
        return Wait().until(d -> !d.getCurrentUrl().startsWith(HomePage.URL)
                || d.findElements(MATCHMAKING).stream().anyMatch(WebElement::isDisplayed));
    }

    /** @return o URL atual */
    public String getUrl() {
        return url();
    }
}

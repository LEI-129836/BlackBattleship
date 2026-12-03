package iscteiul.ista.blackbattleship;

import org.openqa.selenium.*;

/** Page Object da User Story 4. */
public class UserStory4 extends BattleshipPage {
    /** Inicializa a página com o navegador do teste. */
    public UserStory4(WebDriver driver) {
        super(driver);
    }

    private static final By SETTINGS = By.cssSelector("app-header-nav app-settings-menu button");
    private static final By MUSIC = By.id("settings-music-button");

    /** Abre as definições gerais. */
    public void openSettings() {
        WebElement button = wait.until(d -> d.findElements(SETTINGS).stream()
            .filter(WebElement::isDisplayed).filter(WebElement::isEnabled).findFirst().orElse(null));
        button.click();
    }

    /** Lê o estado acessível do interruptor de música. */
    public boolean musicEnabled() {
        String state = visible(MUSIC).getDomAttribute("aria-checked");
        if (!"true".equals(state) && !"false".equals(state)) {
            throw new IllegalStateException("Confirmar aria-checked no botão settings-music-button");
        }
        return Boolean.parseBoolean(state);
    }

    /** Alterna a música e aguarda a mudança do estado. */
    public void toggleMusic() {
        boolean before = musicEnabled();
        click(MUSIC);
        wait.until(d -> musicEnabled() != before);
    }
}

package iscteiul.ista.blackbattleship;

import org.openqa.selenium.*;

/**
 * Page Object da User Story 6:
 * jogar contra o robot.
 */
public class UserStory6 extends BattleshipPage {

    private static final By BOARD =
            By.id("battleships");

    private static final By ROBOT =
            By.xpath("//span[normalize-space(.)='Paper Man']");

    public UserStory6(WebDriver driver) {
        super(driver);
    }

    /**
     * Confirma que o tabuleiro e o adversário
     * estão visíveis.
     *
     * @return true se a partida estiver iniciada
     */
    public boolean robotGameVisible() {
        return visible(BOARD).isDisplayed()
                && visible(ROBOT).isDisplayed();
    }
}
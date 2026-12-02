package iscteiul.ista.blackbattleship;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object da US10 - Posicionamento
 * automático da frota.
 */
public class UserStory10 extends BattleshipPage {

    private final WebDriver browser;

    private static final By BOARD = By.cssSelector(
            "#battleships .current-player table.table-board"
    );

    private static final By CELLS = By.cssSelector(
            "#battleships .current-player table.table-board td"
    );

    public UserStory10(WebDriver driver) {
        super(driver);
        this.browser = driver;
    }

    /**
     * Conta as células ocupadas pela frota.
     *
     * @param expected Número esperado de células ocupadas
     * @return Número de células ocupadas
     */
    public int fleetSize(int expected) {

        visible(BOARD);

        WebDriverWait fleetWait = new WebDriverWait(
                browser, Duration.ofSeconds(25)
        );

        fleetWait.until(d ->
                d.findElements(CELLS).size() == 100
        );

        int occupied = 0;

        for (WebElement cell : browser.findElements(CELLS)) {

            String classes = cell.getDomAttribute("class");

            if (classes != null
                    && !classes.contains("undefined")
                    && !classes.contains("null")) {

                occupied++;
            }
        }

        System.out.println("Celulas ocupadas: " + occupied);
        System.out.println("Celulas esperadas: " + expected);

        return occupied;
    }
}
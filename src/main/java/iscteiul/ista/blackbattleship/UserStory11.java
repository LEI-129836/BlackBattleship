package iscteiul.ista.blackbattleship;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Page Object da US11 - Disparar um míssil simples.
 */
public class UserStory11 extends BattleshipPage {

    private final WebDriver browser;

    private static final By TARGET = By.cssSelector(
            "#battleships .opponent td.cell-2-4"
    );

    private static final By SHOT = By.cssSelector(
            "svg.hit, svg.no-hit"
    );

    public UserStory11(WebDriver driver) {
        super(driver);
        this.browser = driver;
    }

    /**
     * Aguarda pela disponibilidade da célula,
     * dispara um míssil e valida o resultado.
     *
     * @return true se o disparo foi registado
     */
    public boolean fireAndVerify() {

        WebDriverWait shotWait = new WebDriverWait(
                browser, Duration.ofSeconds(30)
        );

        shotWait.until(
                ExpectedConditions.visibilityOfElementLocated(TARGET)
        );

        if (!browser.findElement(TARGET)
                .findElements(SHOT).isEmpty()) {
            throw new IllegalStateException(
                    "A célula já foi atacada"
            );
        }

        shotWait.until(d -> {
            try {
                WebElement cell = d.findElement(TARGET);

                cell.click();

                return true;

            } catch (ElementNotInteractableException |
                     StaleElementReferenceException e) {
                return false;
            }
        });

        return shotWait.until(d ->
                !d.findElement(TARGET)
                        .findElements(SHOT)
                        .isEmpty()
        );
    }
}
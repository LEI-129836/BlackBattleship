package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe base dos Page Objects do jogo Battleship no PaperGames.io.
 *
 * @author Francisco Silva (129868)
 */
public abstract class PaperGamesPage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected PaperGamesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página do jogo e aceita os cookies, se o banner aparecer. */
    public void open() {
        driver.get("https://papergames.io/en/battleship");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector(".fc-cta-consent")))
                    .click();
        } catch (Exception semBanner) {
            // o banner de cookies não apareceu
        }
    }

    /** Espera que o elemento fique clicável, clica e faz uma pequena pausa (como um humano). */
    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

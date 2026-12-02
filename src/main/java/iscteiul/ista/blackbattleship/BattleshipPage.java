package iscteiul.ista.blackbattleship;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Operações comuns da interface pública do jogo.
 */
public class BattleshipPage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private static final By ROBOT = By.xpath(
            "//button[contains(normalize-space(.),'Play vs robot')]"
    );

    private static final By NICK = By.cssSelector(
            "app-guest-registration-dialog input.input-xl"
    );

    private static final By CONTINUE = By.cssSelector(
            "app-guest-registration-dialog button[type='submit']"
    );

    private static final By COOKIES = By.cssSelector(
            "button.fc-cta-do-not-consent"
    );

    /**
     * Inicializa o objeto e as esperas explícitas.
     */
    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );
    }

    /**
     * Abre a página de Batalha Naval.
     */
    public void open() {
        driver.get("https://papergames.io/en/battleship");
        acceptCookies();
    }

    /**
     * Fecha o aviso de cookies sem consentir
     * na publicidade personalizada.
     */
    public void acceptCookies() {

        System.out.println("A procurar cookies...");

        WebDriverWait cookieWait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        WebElement button;

        try {
            button = cookieWait.until(
                    ExpectedConditions.elementToBeClickable(COOKIES)
            );
        } catch (TimeoutException e) {
            System.out.println("Aviso de cookies nao encontrado.");
            return;
        }

        button.click();

        cookieWait.until(
                ExpectedConditions.invisibilityOfElementLocated(COOKIES)
        );

        System.out.println("Pop-up de cookies fechado.");
    }

    /**
     * Clica quando o elemento está disponível.
     */
    protected void click(By locator) {
        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    /**
     * Inicia uma partida e efetua o registo
     * de convidado quando pedido.
     */
    public void startRobot() {

        String originalUrl = driver.getCurrentUrl();

        click(ROBOT);

        wait.until(d ->
                d.findElements(NICK)
                        .stream()
                        .anyMatch(WebElement::isDisplayed)
                        || !d.getCurrentUrl().equals(originalUrl)
        );

        for (WebElement field : driver.findElements(NICK)) {

            if (field.isDisplayed()) {

                field.clear();
                field.sendKeys("tomas");

                click(CONTINUE);

                break;
            }
        }
    }

    /**
     * Obtém um localizador CSS configurado.
     *
     * @throws IllegalStateException se o localizador
     * ainda não foi configurado
     */
    protected By configured(String name) {

        String value = System.getProperty(name, "").trim();

        if (value.isEmpty()) {
            throw new IllegalStateException(
                    "Falta configurar -D" + name
                            + "=<seletor CSS real>"
            );
        }

        return By.cssSelector(value);
    }

    /**
     * Aguarda um elemento visível na interface.
     */
    protected WebElement visible(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }
}
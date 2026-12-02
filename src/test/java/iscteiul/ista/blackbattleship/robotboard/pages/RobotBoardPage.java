package iscteiul.ista.blackbattleship.robotboard.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ElementsCollection;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.CollectionCondition.*;

import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


/**
 * Page Object dos testes de aceitação
 * US4, US6, US10 e US11 com Selenide.
 */
public class RobotBoardPage {

    private static final Duration TIMEOUT =
            Duration.ofSeconds(30);

    @FindBy(css = "app-header-nav app-settings-menu button")
    private ElementsCollection settingsButtons;

    @FindBy(id = "settings-music-button")
    private SelenideElement musicButton;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play vs robot')]")
    private SelenideElement playRobotButton;

    @FindBy(css = "app-guest-registration-dialog input.input-xl")
    private SelenideElement nickname;

    @FindBy(css = "app-guest-registration-dialog button[type='submit']")
    private SelenideElement continueButton;

    @FindBy(id = "battleships")
    private SelenideElement board;

    @FindBy(xpath = "//span[normalize-space(.)='Paper Man']")
    private SelenideElement robot;

    @FindBy(css = "#battleships .current-player table.table-board")
    private SelenideElement playerBoard;

    @FindBy(css = "#battleships .current-player table.table-board td")
    private ElementsCollection playerCells;

    @FindBy(css = "#battleships .opponent td.cell-2-4")
    private SelenideElement targetCell;

    /**
     * Abre a página e inicializa a Page Factory.
     */
    public static RobotBoardPage openGame() {

        open("https://papergames.io/en/battleship");

        RobotBoardPage robotPage =
                page(RobotBoardPage.class);

        robotPage.acceptCookies();

        return robotPage;
    }

    /**
     * Abre as definições gerais do jogo.
     */
    public void openSettings() {

        WebDriver driver = WebDriverRunner.getWebDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(25)
        );

        By SETTINGS = By.cssSelector(
                "app-header-nav app-settings-menu button"
        );

        WebElement button = wait.until(d ->
                d.findElements(SETTINGS)
                        .stream()
                        .filter(WebElement::isDisplayed)
                        .filter(WebElement::isEnabled)
                        .findFirst()
                        .orElse(null)
        );

        button.click();

        musicButton.shouldBe(visible, TIMEOUT);
    }

    /**
     * Obtém o estado atual da música.
     */
    public String musicState() {

        return musicButton
                .shouldBe(visible, TIMEOUT)
                .getDomAttribute("aria-checked");
    }

    /**
     * Alterna o estado da música.
     */
    public void toggleMusic() {

        String previousState = musicState();

        musicButton.shouldBe(visible, enabled)
                .click();

        musicButton.shouldNotHave(
                attribute("aria-checked", previousState),
                TIMEOUT
        );
    }

    /**
     * US6 - Inicia uma partida contra robot.
     */
    public void startRobotGame() {

        playRobotButton
                .shouldBe(visible, TIMEOUT)
                .shouldBe(enabled)
                .scrollIntoView(true)
                .click();

        Wait().withTimeout(TIMEOUT).until(d ->
                nickname.isDisplayed()
                        || board.isDisplayed()
        );

        if (nickname.isDisplayed()) {

            nickname.shouldBe(visible, enabled)
                    .setValue("tomas");

            continueButton.shouldBe(visible, enabled)
                    .click();
        }

        board.shouldBe(visible, TIMEOUT);
    }

    /**
     * Confirma que a partida contra robot está ativa.
     */
    public boolean robotGameVisible() {

        board.shouldBe(visible, TIMEOUT);
        robot.shouldBe(visible, TIMEOUT);

        return board.isDisplayed()
                && robot.isDisplayed();
    }

    /**
     * US10 - Conta as células ocupadas pela frota.
     */
    public int fleetSize() {

        playerBoard.shouldBe(visible, TIMEOUT);

        playerCells.shouldHave(size(100), TIMEOUT);

        int occupied = 0;

        for (SelenideElement cell : playerCells) {

            String classes =
                    cell.getDomAttribute("class");

            if (classes != null
                    && !classes.contains("undefined")
                    && !classes.contains("null")) {

                occupied++;
            }
        }

        System.out.println(
                "Celulas ocupadas: " + occupied
        );

        return occupied;
    }

    /**
     * US11 - Dispara um míssil simples e valida
     * a alteração do estado da célula adversária.
     */
    public void fireMissile() {

        SelenideElement opponentBoard =
                $("#battleships .opponent");

        opponentBoard.shouldBe(visible, TIMEOUT);

        // Aguarda que seja a vez do jogador.
        opponentBoard.shouldNotHave(
                cssClass("disable"), TIMEOUT
        );

        targetCell.shouldBe(visible, TIMEOUT);

        SelenideElement intersection =
                targetCell.$("svg.intersection");

        intersection.shouldBe(visible, TIMEOUT);

        // Guarda o estado antes do disparo.
        String before =
                intersection.getDomAttribute("class");

        intersection.shouldNotHave(cssClass("hit"));
        intersection.shouldNotHave(cssClass("no-hit"));

        // Dispara o míssil.
        intersection.click();

        // Aguarda pelo registo do disparo.
        intersection.shouldNotHave(
                attribute("class", before), TIMEOUT
        );

        System.out.println("Estado antes: " + before);

        System.out.println("Estado depois: "
                + intersection.getDomAttribute("class"));
    }
    /**
     * Fecha o aviso de consentimento de cookies.
     */
    public void acceptCookies() {

        SelenideElement cookieButton =
                $("button.fc-cta-do-not-consent");

        try {

            cookieButton.shouldBe(
                    visible, Duration.ofSeconds(15)
            );

        } catch (AssertionError e) {
            return;
        }

        cookieButton.click();

        cookieButton.shouldNotBe(
                visible, Duration.ofSeconds(15)
        );
    }
}
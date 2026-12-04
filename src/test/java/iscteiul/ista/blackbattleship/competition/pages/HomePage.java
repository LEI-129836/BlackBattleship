package iscteiul.ista.blackbattleship.competition.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Página inicial do Battleship no PaperGames.io.
 *
 * <p>Ponto de partida das US17 a US20: abre o site, aceita as cookies e navega
 * para as restantes páginas-objeto.</p>
 *
 * @author Francisco Silva (129868)
 */
public class HomePage {

    private static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = ".fc-cta-consent")
    private SelenideElement acceptCookiesButton;

    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    @FindBy(xpath = "//a[contains(.,'See all')]")
    private SelenideElement seeAllLink;

    @FindBy(xpath = "//a[contains(.,'Learn more') and contains(@href,'ranka')]")
    private SelenideElement rankaLink;

    @FindBy(xpath = "//a[contains(.,'Create tournament') and contains(@href,'game=Battleships')]")
    private SelenideElement createTournamentLink;

    /** Abre a página inicial e aceita as cookies, se o aviso aparecer. */
    public static HomePage openPage() {
        open(URL);
        HomePage home = page(HomePage.class);
        home.acceptCookies();
        return home;
    }

    private void acceptCookies() {
        try {
            acceptCookiesButton.shouldBe(visible, Duration.ofSeconds(10)).click();
        } catch (AssertionError semAvisoDeCookies) {
            // as cookies já tinham sido aceites
        }
    }

    /** US17 — Inicia uma partida contra o robot. */
    public GamePage playVsRobot(String nickname) {
        playVsRobotButton.click();
        GamePage game = page(GamePage.class);
        game.setNicknameIfAsked(nickname);
        return game;
    }

    /** US18 / US19 — Abre o torneio diário ("See all"). */
    public TournamentPage openDailyTournament() {
        seeAllLink.click();
        webdriver().shouldHave(urlContaining("/t/"));
        return page(TournamentPage.class);
    }

    /** US18 — Abre o ranking global RANKA ("Learn more"). */
    public RankingPage openGlobalRanking() {
        rankaLink.click();
        webdriver().shouldHave(urlContaining("ranka"));
        return page(RankingPage.class);
    }

    /** US20 — Abre o formulário de criação de torneio. */
    public CreateTournamentPage openCreateTournament() {
        createTournamentLink.click();
        return page(CreateTournamentPage.class);
    }
}

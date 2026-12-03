package iscteiul.ista.blackbattleship.competition.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.competition.pages.CreateTournamentPage;
import iscteiul.ista.blackbattleship.competition.pages.GamePage;
import iscteiul.ista.blackbattleship.competition.pages.HomePage;
import iscteiul.ista.blackbattleship.competition.pages.TournamentPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test suite "Competição: Torneios e Rankings" com Selenide (US17 a US20).
 *
 * @author Francisco Silva (129868)
 */
@Feature("Competição: Torneios e Rankings")
public class CompetitionTest {

    private static final String NICKNAME = "Player129868";

    private HomePage home;

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    void setUp() {
        home = HomePage.openPage();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US17 — Abandonar partida ou jogar novamente")
    @DisplayName("US17 — Desistir de uma partida contra o robot e jogar novamente")
    void abortGameAndPlayAgain() {
        GamePage game = home.playVsRobot(NICKNAME);
        assertTrue(game.isGameInProgress());

        game.abortGame();
        game.playAgain(NICKNAME);
        assertTrue(game.isGameInProgress());
    }

    @Test
    @Story("US18 — Consultar classificações e ranking global")
    @DisplayName("US18 — Consultar a classificação diária")
    void dailyLeaderboard() {
        assertTrue(home.openDailyTournament().isLeaderboardVisible());
    }

    @Test
    @Story("US18 — Consultar classificações e ranking global")
    @DisplayName("US18 — Consultar o ranking global RANKA")
    void globalRanking() {
        assertEquals("RANKA", home.openGlobalRanking().getHeading());
    }

    @Test
    @Story("US19 — Consultar torneios diários e campeonatos")
    @DisplayName("US19 — Consultar o torneio diário, as partidas e os participantes")
    void dailyTournament() {
        TournamentPage tournament = home.openDailyTournament();
        assertTrue(tournament.getTournamentName().startsWith("Battleships"));

        tournament.openMatches();
        assertTrue(tournament.getUrl().contains("tab=matches"));

        tournament.openParticipants();
        assertTrue(tournament.getUrl().contains("tab=participants"));
    }

    @Test
    @Story("US20 — Criar ou participar num torneio privado")
    @DisplayName("US20 — Preencher o formulário de um torneio privado (sem o criar)")
    void createPrivateTournament() {
        CreateTournamentPage form = home.openCreateTournament();
        form.fillTournament("Torneio ES 129868");
        assertTrue(form.canCreate());
    }
}

package iscteiul.ista.blackbattleship.multiplayer.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideConfig;
import com.codeborne.selenide.SelenideDriver;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.multiplayer.pages.GuestPage;
import iscteiul.ista.blackbattleship.multiplayer.pages.HomePage;
import iscteiul.ista.blackbattleship.multiplayer.pages.RoomPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test suite "Multijogador e Interação" com Selenide (US7, US8, US9 e US16).
 *
 * @author Daniel Silva (129859)
 */
@Feature("Multijogador e Interação")
public class MultiplayerTest {

    private static final String NICKNAME = "Daniel129859";

    private HomePage home;

    /** Configura o Chrome e liga o Selenide ao Allure (passos + screenshots). */
    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Abre a página inicial antes de cada teste. */
    @BeforeEach
    void setUp() {
        home = HomePage.openPage();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US7 — Criar link de convite para amigo")
    @DisplayName("US7 — Play with a friend gera um link de convite")
    void createInviteLink() {
        RoomPage room = home.playWithFriend(NICKNAME);

        assertTrue(room.getInviteLink().startsWith("https://papergames.io/en/r/"));
        assertTrue(room.getUrl().contains("/r/"));
    }

    @Test
    @Story("US8 — Entrar por link de convite")
    @DisplayName("US8 — O convidado entra na sala através do link")
    void joinRoomByInviteLink() {
        RoomPage room = home.playWithFriend(NICKNAME);
        String link = room.getInviteLink();
        String roomCode = link.split("/r/")[1].split("/")[0];

        SelenideDriver guestBrowser = new SelenideDriver(new SelenideConfig()
                .browser("chrome").browserSize("1280x900").timeout(15000));
        try {
            GuestPage guest = new GuestPage(guestBrowser).joinByLink(link, "Convidado129859");

            assertTrue(guest.isInRoom());
            assertTrue(guest.getUrl().contains(roomCode));
            assertTrue(room.isFriendJoined());
        } finally {
            guestBrowser.close();
        }
    }

    @Test
    @Story("US9 — Jogar online contra adversário aleatório")
    @DisplayName("US9 — Play online começa a procurar um adversário")
    void playOnlineStartsMatchmaking() {
        assertTrue(home.playOnline(NICKNAME).isMatchmakingStarted());
    }

    @Test
    @Story("US16 — Enviar emojis ou mensagens de chat na partida")
    @DisplayName("US16 — Enviar uma mensagem no chat da sala")
    void sendChatMessage() {
        RoomPage room = home.playWithFriend(NICKNAME);
        String message = "Ola, sou o 129859!";

        room.sendMessage(message);

        assertTrue(room.isMessageShown(message));
        assertTrue(room.isMessageInputEmpty());
    }
}

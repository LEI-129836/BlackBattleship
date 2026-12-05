package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes da US8 — Entrar por link de convite.
 *
 * <p>Usa dois browsers: um para o anfitrião, que cria o link (US7), e outro
 * para o convidado, que entra na sala através desse link.</p>
 *
 * @author Daniel Silva (129859)
 */
public class UserStory8Test {

    private WebDriver hostDriver;
    private WebDriver guestDriver;

    /** Abre dois Chrome independentes (cada um com o seu perfil). */
    @BeforeEach
    public void setUp() {
        // janelas largas: em janelas estreitas o site esconde o link de convite
        hostDriver = new ChromeDriver();
        hostDriver.manage().window().setPosition(new Point(0, 0));
        hostDriver.manage().window().setSize(new Dimension(1400, 1000));
        guestDriver = new ChromeDriver();
        guestDriver.manage().window().setPosition(new Point(500, 0));
        guestDriver.manage().window().setSize(new Dimension(1400, 1000));
    }

    /** Fecha os dois Chrome depois de cada teste. */
    @AfterEach
    public void tearDown() {
        hostDriver.quit();
        guestDriver.quit();
    }

    /** O convidado abre o link e entra na mesma sala do anfitrião. */
    @Test
    public void joinRoomByInviteLink() {
        UserStory7 host = new UserStory7(hostDriver);
        host.open();
        host.playWithFriend("Daniel129859");
        String link = host.getInviteLink();
        String roomCode = link.split("/r/")[1].split("/")[0];

        UserStory8 guest = new UserStory8(guestDriver);
        guest.joinByLink(link, "Convidado129859");

        assertTrue(guest.isInRoom());
        assertTrue(guest.getCurrentUrl().contains(roomCode),
                "O convidado devia estar na sala " + roomCode);

        // quando o convidado entra, o anfitrião deixa de ver o ecrã "Share this link"
        boolean inviteGone = new WebDriverWait(hostDriver, Duration.ofSeconds(20))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("app-invite-friend")));
        assertTrue(inviteGone, "O anfitrião devia deixar de ver o link de convite");
    }
}

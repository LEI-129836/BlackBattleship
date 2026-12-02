package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US19 — Consultar torneios diários e campeonatos.
 *
 * @author Francisco Silva (129868)
 */
public class UserStory19 extends PaperGamesPage {

    @FindBy(xpath = "//a[contains(.,'See all')]")
    private WebElement seeAllLink;

    @FindBy(css = "h1")
    private WebElement tournamentName;

    @FindBy(xpath = "//a[contains(@class,'mdc-tab') and contains(.,'Matches')]")
    private WebElement matchesTab;

    @FindBy(xpath = "//a[contains(@class,'mdc-tab') and contains(.,'Participants')]")
    private WebElement participantsTab;

    public UserStory19(WebDriver driver) {
        super(driver);
    }

    /** Abre o torneio diário ("See all"). */
    public void openDailyTournament() {
        click(seeAllLink);
    }

    /** @return nome do torneio */
    public String getTournamentName() {
        return wait.until(ExpectedConditions.visibilityOf(tournamentName)).getText();
    }

    /** Abre o separador "Matches". */
    public void openMatches() {
        click(matchesTab);
    }

    /** Abre o separador "Participants". */
    public void openParticipants() {
        click(participantsTab);
    }

    /** @return URL atual */
    public String getUrl() {
        return driver.getCurrentUrl();
    }
}

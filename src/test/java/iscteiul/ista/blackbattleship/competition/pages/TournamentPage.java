package iscteiul.ista.blackbattleship.competition.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página do torneio diário (US18 e US19).
 *
 * @author Francisco Silva (129868)
 */
public class TournamentPage {

    @FindBy(css = "h1")
    private SelenideElement tournamentName;

    @FindBy(css = "table")
    private SelenideElement leaderboardTable;

    @FindBy(xpath = "//a[contains(@class,'mdc-tab') and contains(.,'Matches')]")
    private SelenideElement matchesTab;

    @FindBy(xpath = "//a[contains(@class,'mdc-tab') and contains(.,'Participants')]")
    private SelenideElement participantsTab;

    /** @return nome do torneio */
    public String getTournamentName() {
        return tournamentName.shouldBe(visible).getText();
    }

    /** @return {@code true} se a tabela de classificação estiver visível */
    public boolean isLeaderboardVisible() {
        return leaderboardTable.shouldBe(visible).isDisplayed();
    }

    /** Abre o separador "Matches". */
    public void openMatches() {
        matchesTab.click();
    }

    /** Abre o separador "Participants". */
    public void openParticipants() {
        participantsTab.click();
    }

    /** @return URL atual */
    public String getUrl() {
        return WebDriverRunner.url();
    }
}

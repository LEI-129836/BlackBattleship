package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US18 — Consultar classificações e ranking global.
 *
 * @author Francisco Silva (129868)
 */
public class UserStory18 extends PaperGamesPage {

    @FindBy(xpath = "//a[contains(.,'See all')]")
    private WebElement seeAllLink;

    @FindBy(css = "table")
    private WebElement leaderboardTable;

    @FindBy(xpath = "//a[contains(.,'Learn more') and contains(@href,'ranka')]")
    private WebElement rankaLink;

    @FindBy(css = "h1")
    private WebElement heading;

    public UserStory18(WebDriver driver) {
        super(driver);
    }

    /** Abre a classificação diária ("See all"). */
    public void openDailyLeaderboard() {
        click(seeAllLink);
    }

    /** @return {@code true} se a tabela da classificação estiver visível */
    public boolean isLeaderboardVisible() {
        return wait.until(ExpectedConditions.visibilityOf(leaderboardTable)).isDisplayed();
    }

    /** Abre o ranking global RANKA ("Learn more"). */
    public void openGlobalRanking() {
        click(rankaLink);
    }

    /** @return título principal da página */
    public String getHeading() {
        return wait.until(ExpectedConditions.visibilityOf(heading)).getText();
    }
}

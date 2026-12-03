package iscteiul.ista.blackbattleship.competition.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página do ranking global RANKA (US18).
 *
 * @author Francisco Silva (129868)
 */
public class RankingPage {

    @FindBy(css = "h1")
    private SelenideElement heading;

    /** @return título principal da página */
    public String getHeading() {
        return heading.shouldBe(visible).getText();
    }
}

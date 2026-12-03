package iscteiul.ista.blackbattleship.competition.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Formulário de criação de torneio privado (US20).
 *
 * <p>O formulário é preenchido mas não é submetido, para não criar um torneio real no site.</p>
 *
 * @author Francisco Silva (129868)
 */
public class CreateTournamentPage {

    @FindBy(id = "tf-name")
    private SelenideElement nameInput;

    @FindBy(xpath = "//input[@value='bracket']/ancestor::label")
    private SelenideElement bracketOption;

    @FindBy(xpath = "//button[contains(.,'Create and share')]")
    private SelenideElement createAndShareButton;

    /** Escreve o nome do torneio e escolhe o formato Bracket (eliminação direta). */
    public void fillTournament(String name) {
        nameInput.setValue(name);
        bracketOption.click();
    }

    /** @return {@code true} se o botão "Create and share" estiver ativo */
    public boolean canCreate() {
        return createAndShareButton.shouldBe(visible).isEnabled();
    }
}

package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da US20 — Criar um torneio privado.
 *
 * <p>O formulário é preenchido mas não é submetido, para não criar um torneio real no site.</p>
 *
 * @author Francisco Silva (129868)
 */
public class UserStory20 extends PaperGamesPage {

    @FindBy(xpath = "//a[contains(.,'Create tournament') and contains(@href,'game=Battleships')]")
    private WebElement createTournamentButton;

    @FindBy(id = "tf-name")
    private WebElement nameInput;

    @FindBy(xpath = "//input[@value='bracket']/ancestor::label")
    private WebElement bracketOption;

    @FindBy(xpath = "//button[contains(.,'Create and share')]")
    private WebElement createAndShareButton;

    public UserStory20(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre o formulário de criação de torneio, escreve o nome e escolhe o formato Bracket.
     *
     * @param name nome do torneio
     */
    public void fillTournament(String name) {
        click(createTournamentButton);
        wait.until(ExpectedConditions.visibilityOf(nameInput)).sendKeys(name);
        click(bracketOption);
    }

    /** @return {@code true} se o botão "Create and share" estiver ativo */
    public boolean canCreate() {
        return wait.until(ExpectedConditions.visibilityOf(createAndShareButton)).isEnabled();
    }
}

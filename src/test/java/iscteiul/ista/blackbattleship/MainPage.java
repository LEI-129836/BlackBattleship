package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

// page_url = https://www.jetbrains.com/
public class MainPage {
    @FindBy(xpath = "//*[@data-test-marker='Products']")
    public WebElement seeDeveloperToolsButton;

    @FindBy(xpath = "//*[@data-test='suggestion-link']")
    public WebElement findYourToolsButton;

    @FindBy(xpath = "//div[@data-test='main-menu-item' and @data-test-marker='Products']")
    public WebElement toolsMenu;

    @FindBy(css = "div[data-test='main-submenu']")
    public WebElement menuPopup;

    @FindBy(css = "[data-test='site-header-search-action']")
    public WebElement searchButton;

    @FindBy(css = "input[data-test='input__inner']")
    public WebElement searchField;

    @FindBy(css = "h1")
    public WebElement productsPageHeading;

    @FindBy(css = "button[class='ch2-btn ch2-allow-all-btn ch2-btn-primary']")
    public WebElement cookieAllowButton;

    public MainPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    /**
     * Closes the cookie consent popup by clicking the "Allow All" button if visible.
     * This method encapsulates the interaction with the popup element.
     */
    public void closePopUp() {
        try {
            if (cookieAllowButton.isDisplayed()) {
                cookieAllowButton.click();
            }
        } catch (Exception ignored) {
            // Cookie banner may not be displayed depending on region/session
        }
    }
}

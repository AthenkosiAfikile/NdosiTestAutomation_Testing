package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {

    WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//h2[contains(text(),'Welcome back')]")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//button[contains(.,'Learn') or contains(.,'My Learning')]")
    private WebElement learnMenu;

    @FindBy(xpath = "//*[contains(text(),'Learning Materials')]")
    private WebElement learningMaterialsOption;

    @FindBy(xpath = "//*[contains(text(),'Web Automation Advance')]")
    private WebElement webAutomationAdvanceButton;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public String getLoggedInUsername() {

        String text = wait.until(ExpectedConditions.visibilityOf(welcomeMessage)).getText();

        // Remove prefix
        text = text.replace("Welcome back,", "").trim();

        // Remove emoji if present
        text = text.replaceAll("[^a-zA-Z ]", "").trim();

        return text;
    }

    public boolean isDashboardDisplayedWithUser(String expectedName) {
        String actualName = getLoggedInUsername();
        return actualName.equalsIgnoreCase(expectedName);
    }

    public void openLearnMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(learnMenu)).click();
    }

    public void clickLearningMaterials() {
        wait.until(ExpectedConditions.elementToBeClickable(learningMaterialsOption));
        learningMaterialsOption.click();
    }

    public void clickWebAutomationAdvance() {
        wait.until(ExpectedConditions.elementToBeClickable(webAutomationAdvanceButton));
        webAutomationAdvanceButton.click();
    }
}
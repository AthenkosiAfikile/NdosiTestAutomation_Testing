package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "overview-hero")
    private WebElement overviewHero;

    @FindBy(xpath = "//*[@class=\"user-pill\"]")
    private WebElement loginButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public boolean isHomePageDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(overviewHero));
        return overviewHero.isDisplayed();
    }
}
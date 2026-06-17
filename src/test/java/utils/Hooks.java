package utils;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseTest {

    @Before
    public void setUp() {

        String browser = System.getProperty("browser", "chrome");
        driver = BrowserFactory.initDriver(browser);

        driver.get(devBaseUrl);
        homePage = new pages.HomePage(driver);
        loginPage = new pages.LoginPage(driver);
        dashboardPage = new pages.DashboardPage(driver);
        inventoryPage = new pages.InventoryPage(driver);
    }

    @After
    public void tearDown() {
        BrowserFactory.quitDriver();
    }
}
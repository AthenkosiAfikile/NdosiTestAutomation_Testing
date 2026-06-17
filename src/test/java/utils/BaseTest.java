package utils;

import org.openqa.selenium.WebDriver;
import pages.*;

public class BaseTest {

    protected static String devBaseUrl = System.getProperty("url", "https://ndosisimplifiedautomation.vercel.app/");
    protected static String baseUrl = System.getProperty("url", "https://www.ndosiautomation.co.za/");


    protected static WebDriver driver;
    protected static HomePage homePage;
    protected static LoginPage loginPage;
    protected static DashboardPage dashboardPage;
    protected static InventoryPage inventoryPage;

}
package stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Assert;
import testdata.LoginData;
import testdata.ProductData;
import utils.BaseTest;

public class Steps extends BaseTest {

    @Given("the user is on the Ndosi Automation homepage")
    public void the_user_is_on_the_ndosi_automation_homepage() throws InterruptedException {
        Assert.assertTrue(
                homePage.isHomePageDisplayed(),
                "Home page is not displayed");

        Thread.sleep(2000);
    }

    @When("the user navigates to the login page")
    public void the_user_navigates_to_the_login_page() throws InterruptedException {
        loginPage.clickLoginNavButton();
        Thread.sleep(2000);
    }

    @When("the user logs in with valid credentials")
    public void the_user_logs_in_with_valid_credentials() throws InterruptedException {

        loginPage.login(
                LoginData.getEmail(),
                LoginData.getPassword());

        Thread.sleep(2000);
    }

    @Then("the dashboard should be displayed")
    public void the_dashboard_should_be_displayed() throws InterruptedException {
        Assert.assertTrue(
                dashboardPage.isDashboardDisplayedWithUser(LoginData.getName()),
                "Dashboard is not displayed");
        Thread.sleep(2000);
    }

    @When("the user opens the Learn menu")
    public void theUserOpensTheLearnMenu() throws InterruptedException {
        dashboardPage.openLearnMenu();
        Thread.sleep(2000);
    }

    @And("the user clicks Learning Materials")
    public void theUserClicksLearningMaterials() throws InterruptedException {
        dashboardPage.clickLearningMaterials();
        Thread.sleep(2000);
    }

    @When("the user opens Web Automation Advance")
    public void the_user_opens_web_automation_advance() throws InterruptedException {
        dashboardPage.clickWebAutomationAdvance();
        Thread.sleep(2000);
    }

    @Then("the inventory form should be displayed")
    public void the_inventory_form_should_be_displayed() throws InterruptedException {
        inventoryPage.isInventoryFormDisplayed();
        Thread.sleep(2000);
    }

    @When("the user completes the inventory form using Excel data")
    public void theUserCompletesTheInventoryFormUsingExcelData() {

        inventoryPage.completeInventoryForm(
                ProductData.getDeviceType(),
                ProductData.getBrand(),
                ProductData.getStorage(),
                ProductData.getColor(),
                ProductData.getQuantity(),
                ProductData.getDeliveryAddress());
    }

    @Then("the subtotal should be calculated correctly before proceeding")
    public void theSubtotalShouldBeCalculatedCorrectlyBeforeProceeding() {
        inventoryPage.getUnitPriceBeforeNext();
        inventoryPage.verifySubtotalBeforeNext(
                ProductData.getQuantity()
        );
        inventoryPage.getSubtotalBeforeNext();
    }

    @When("the user reviews the order")
    public void the_user_reviews_the_order() {

        inventoryPage.clickNext();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String discountCode = ProductData.getDiscountCode();
        if (discountCode != null && !discountCode.trim().isEmpty()) {
            inventoryPage.applyDiscountCode(discountCode);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Then("the discount should be applied correctly")
    public void theDiscountShouldBeAppliedCorrectly() {
        Assert.assertTrue(
                inventoryPage.verifyDiscountApplied(),
                "Discount was not applied correctly"
        );
    }

    @And("the total should include the discount")
    public void theTotalShouldIncludeTheDiscount() {
        Assert.assertTrue(
                inventoryPage.verifyTotalWithDiscountApplied(),
                "Total does not include the applied discount"
        );
    }


    @When("the user adds the product to cart")
    public void the_user_adds_the_product_to_cart() {
        inventoryPage.clickAddToCart();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @And("the grand total should match the discounted total")
    public void theGrandTotalShouldMatchTheDiscountedTotal() {
        Assert.assertTrue(
                inventoryPage.verifyGrandTotalEqualsTotalAfterDiscount(),
                "Grand total does not match the discounted total"
        );
    }

    @When("the user places the order")
    public void the_user_places_the_order() {
        // Review cart then place order
        inventoryPage.clickReviewCartOrder();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        inventoryPage.clickPlaceOrder();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("the order should be successful")
    public void the_order_should_be_successful() {
        Assert.assertTrue(
                inventoryPage.isOrderSuccessful(),
                "Order was not successful"
        );
    }

    @When("the user opens the invoice")
    public void the_user_opens_the_invoice() {
        // Attempt to open/review invoice by clicking review order (if applicable)
        inventoryPage.clickViewInvoice();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

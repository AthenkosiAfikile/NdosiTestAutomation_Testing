package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "inventory-card")
    private WebElement inventoryFormTitle;

    @FindBy(xpath = "//label[contains(text(),'Device Type')]/following::select[1]")
    private WebElement deviceTypeDropdown;

    @FindBy(xpath = "//label[contains(text(),'Brand')]/following::select[1]")
    private WebElement brandDropdown;

    @FindBy(xpath = "//label[contains(text(),'Color')]/following::select[1]")
    private WebElement colorDropdown;

    @FindBy(xpath = "//label[contains(text(),'Quantity')]/following::input[1]")
    private WebElement quantityField;

    @FindBy(xpath = "//label[contains(text(),'Delivery Address')]/following::input[1]")
    private WebElement deliveryAddressField;

    @FindBy(id = "unit-price-value")
    private WebElement unitPriceValue;

    @FindBy(id = "subtotal-value")
    private WebElement subtotalValue;

    @FindBy(xpath = "//button[normalize-space()='Next']")
    private WebElement nextButton;

    @FindBy(id = "base-price-value")
    private WebElement subtotalRow;

    @FindBy(id = "breakdown-total-value")
    private WebElement totalRow;

    @FindBy(id = "breakdown-discount-value")
    private WebElement discountRow;

    @FindBy(xpath = "//button[normalize-space()='Apply']")
    private WebElement applyButton;

    @FindBy(xpath = "//div[contains(@data-testid,'cart-item-total') and contains(text(),'R')]")
    private WebElement cartItemTotal;

    @FindBy(id = "cart-grand-total-value")
    private WebElement grandTotalRow;

    @FindBy(id = "add-to-cart-btn")
    private WebElement addToCartBtn;

    @FindBy(xpath = "//input[contains(@placeholder,'e.g. SAVE10')]")
    private WebElement discountCodeField;

    @FindBy(id = "apply-discount-btn")
    private WebElement applyDiscountButton;

    @FindBy(xpath = "//*[contains(text(),'Subtotal')]/following::*[contains(text(),'R')][1]")
    private WebElement subtotalAmount;

    @FindBy(xpath = "//*[contains(text(),'Discount')]/following::*[contains(text(),'R')][1]")
    private WebElement discountAmount;

    @FindBy(xpath = "//*[normalize-space()='Total']/following::*[contains(text(),'R')][1]")
    private WebElement totalAmount;

    @FindBy(xpath = "//*[contains(text(),'Grand Total:')]")
    private WebElement grandTotalAmount;

    @FindBy(id = "add-to-cart-btn")
    private WebElement addToCartButton;

    @FindBy(xpath = "//button[contains(text(),'Review Cart Order')]")
    private WebElement reviewCartOrderButton;

    @FindBy(id = "view-history-btn")
    private WebElement viewInvoiceButton;

    @FindBy(xpath = "//button[contains(text(),'Place Order')]")
    private WebElement placeOrderButton;

    @FindBy(xpath = "//h4[contains(text(),'Order Successful')]")
    private WebElement orderSuccessfulMessage;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void isInventoryFormDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(inventoryFormTitle)).isDisplayed();
    }

    public void selectDeviceType(String deviceType) {
        wait.until(ExpectedConditions.elementToBeClickable(deviceTypeDropdown));
        new Select(deviceTypeDropdown).selectByVisibleText(deviceType);
    }

    public void selectBrand(String brand) {
        wait.until(ExpectedConditions.elementToBeClickable(brandDropdown));
        new Select(brandDropdown).selectByVisibleText(brand);
    }

    public void selectStorage(String storage) {
        WebElement storageOption = wait.until(ExpectedConditions.elementToBeClickable(
                org.openqa.selenium.By.xpath("//label[contains(normalize-space(),'" + storage + "')]")
        ));
        storageOption.click();
    }

    public void selectColor(String color) {
        wait.until(ExpectedConditions.elementToBeClickable(colorDropdown));
        new Select(colorDropdown).selectByVisibleText(color);
    }

    public void enterQuantity(String quantity) {
        wait.until(ExpectedConditions.visibilityOf(quantityField));
        quantityField.clear();
        quantityField.sendKeys(quantity);
    }

    public void enterDeliveryAddress(String address) {
        wait.until(ExpectedConditions.visibilityOf(deliveryAddressField));
        deliveryAddressField.clear();
        deliveryAddressField.sendKeys(address);
    }

    public void completeInventoryForm(String deviceType, String brand, String storage,
                                      String color, String quantity, String address) {
        selectDeviceType(deviceType);
        selectBrand(brand);
        selectStorage(storage);
        selectColor(color);
        enterQuantity(quantity);
        enterDeliveryAddress(address);
    }

    public void verifySubtotalBeforeNext(String quantity) {
        double unitPrice = getUnitPriceBeforeNext();
        double actualSubtotal = getSubtotalBeforeNext();
        double expectedSubtotal = unitPrice * Integer.parseInt(quantity);

        if (round(actualSubtotal) != round(expectedSubtotal)) {
            throw new AssertionError("Subtotal mismatch: expected " + expectedSubtotal + " but got " + actualSubtotal);
        }

    }

    public double getUnitPriceBeforeNext() {

        String text = wait.until(ExpectedConditions.visibilityOf(unitPriceValue)).getText();

        // Match any currency value like R480.00
        Pattern pattern = Pattern.compile("R?\\s*([0-9,.]+)");
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return extractAmount(matcher.group(1));
        }

        throw new RuntimeException("Unit price not found in text: " + text);
    }

    public double getSubtotalBeforeNext() {

        String text = wait.until(
                ExpectedConditions.visibilityOf(subtotalValue)
        ).getText();

        return extractAmount(text);
    }

    public void clickNext() {

        scrollToElement(nextButton);

        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    public void applyDiscountCode(String discountCode) {
        scrollToElement(discountCodeField);
        wait.until(ExpectedConditions.visibilityOf(discountCodeField));
        discountCodeField.clear();
        discountCodeField.sendKeys(discountCode);
        wait.until(ExpectedConditions.elementToBeClickable(applyDiscountButton)).click();
    }

    public double getSubtotalAfterNext() {

        scrollToElement(subtotalRow);

        String text = wait.until(
                ExpectedConditions.visibilityOf(subtotalRow)
        ).getText();

        return extractAmount(text);
    }

    public double getSubtotalAfterDiscount() {

        scrollToElement(totalRow);

        String text = wait.until(
                ExpectedConditions.visibilityOf(totalRow)
        ).getText();

        return extractAmount(text);
    }

    public double getDiscountAmount() {

        scrollToElement(discountRow);

        String text = wait.until(
                ExpectedConditions.visibilityOf(discountRow)
        ).getText();

        return extractAmount(text);
    }

    public double getTotalAfterDiscountToCompare() {

        scrollToElement(cartItemTotal);

        String text = wait.until(
                ExpectedConditions.visibilityOf(cartItemTotal)
        ).getText();

        return extractAmount(text);
    }

    public double getGrandTotal() {

        scrollToElement(grandTotalRow);

        String text = wait.until(
                ExpectedConditions.visibilityOf(grandTotalRow)
        ).getText();

        return extractAmount(text);
    }

    public boolean verifyDiscountApplied() {

        double subtotal = getSubtotalAfterDiscount();
        double discount = getDiscountAmount();

        System.out.println("Subtotal after next: " + subtotal);
        System.out.println("Discount amount: " + discount);

        return discount > 0 && discount < subtotal;
    }

    public boolean verifyTotalWithDiscountApplied() {
        double subtotal = getSubtotalAfterNext();
        double discount = getDiscountAmount();
        double actualTotal = getSubtotalAfterDiscount();
        double expectedTotal = subtotal - discount;

        System.out.println("Subtotal after next: " + subtotal);
        System.out.println("Discount amount: " + discount);
        System.out.println("Actual total after discount: " + actualTotal);
        System.out.println("Expected total after discount: " + expectedTotal);

        return round(actualTotal) == round(expectedTotal);
    }

    public boolean verifyGrandTotalEqualsTotalAfterDiscount() {
        double totalAfterDiscount = getTotalAfterDiscountToCompare();
//        double totalAfterDiscount = getSubtotalAfterDiscount();
        double grandTotal = getGrandTotal();

        System.out.println("Total after discount: " + totalAfterDiscount);
        System.out.println("Grand total: " + grandTotal);

        return round(grandTotal) == round(totalAfterDiscount);
    }

    public void clickAddToCart() {
        scrollToElement(addToCartButton);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public void clickReviewCartOrder() {
        scrollToElement(reviewCartOrderButton);
        wait.until(ExpectedConditions.elementToBeClickable(reviewCartOrderButton)).click();
    }

    public void clickPlaceOrder() {
        scrollToElement(placeOrderButton);
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }

    public boolean isOrderSuccessful() {
        scrollToElement(orderSuccessfulMessage);
        return wait.until(ExpectedConditions.visibilityOf(orderSuccessfulMessage)).isDisplayed();
    }

    public void clickViewInvoice() {
        scrollToElement(viewInvoiceButton);
        wait.until(ExpectedConditions.elementToBeClickable(viewInvoiceButton)).click();
    }

    private double extractAmount(String text) {

        Pattern pattern = Pattern.compile("-?R?\\s*([0-9]+(?:,[0-9]{3})*(?:\\.\\d{2})|[0-9]+(?:\\.\\d{2})?)");
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            String amount = matcher.group(1).replace(",", "");
            return Math.abs(Double.parseDouble(amount));
        }

        throw new RuntimeException("No amount found in text: " + text);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    private void scrollToElement(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
                element
        );
    }
}
package testdata;

import org.testng.annotations.Test;
import utils.ExcelReader;

public class ProductData {

    private static final String SHEET_NAME = "ProductData";
    private static final int DATA_ROW = 1;

    public static String getDeviceType() {
        return ExcelReader.getCellData(SHEET_NAME, DATA_ROW, 0);
    }

    public static String getBrand() {
        return ExcelReader.getCellData(SHEET_NAME, DATA_ROW, 1);
    }

    public static String getStorage() {
        return ExcelReader.getCellData(SHEET_NAME, DATA_ROW, 2);
    }

    public static String getColor() {
        return ExcelReader.getCellData(SHEET_NAME, DATA_ROW, 3);
    }

    public static String getQuantity() {
        return ExcelReader.getCellData(SHEET_NAME, DATA_ROW, 4);
    }

    public static String getDeliveryAddress() {
        return ExcelReader.getCellData(SHEET_NAME, DATA_ROW, 5);
    }

    public static String getDiscountCode() {
        return ExcelReader.getCellData(SHEET_NAME, DATA_ROW, 6);
    }

    @Test
    public void test() {
        System.out.println("Device Type: " + getDeviceType());
        System.out.println("Brand: " + getBrand());
        System.out.println("Storage: " + getStorage());
        System.out.println("Color: " + getColor());
        System.out.println("Quantity: " + getQuantity());
        System.out.println("Delivery Address: " + getDeliveryAddress());
        System.out.println("Discount Code: " + getDiscountCode());
    }
}

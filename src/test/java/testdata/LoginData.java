package testdata;

import org.testng.annotations.Test;
import utils.ExcelReader;

public class LoginData {

    public static String getEmail() {
        return ExcelReader.getCellData("LoginData", 1, 0);
    }

    public static String getPassword() {
        return ExcelReader.getCellData("LoginData", 1, 1);
    }

    public static String getName() {
        return ExcelReader.getCellData("LoginData", 1, 2);
    }

    @Test
    public void test() {
        System.out.println("Email: " + getEmail());
        System.out.println("Password: " + getPassword());
        System.out.println("Name: " + getName());
    }
}
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExcelUtils;

public class LoginTest extends BaseTest {

    private static final String EXCEL_PATH = System.getProperty("user.dir")
        + "\\src\\test\\resources\\testdata.xlsx";
    private static final String SHEET_NAME = "Sheet1";

    private static final int COL_USERNAME = 0;
    private static final int COL_PASSWORD = 1;
    private static final int COL_TESTCASE = 2;

    @Test(priority = 1, description = "Valid login should redirect to dashboard")
    public void testValidLogin() throws Exception {
        ExcelUtils excel = new ExcelUtils(EXCEL_PATH, SHEET_NAME);
        String username = excel.getCellData(1, COL_USERNAME);
        String password = excel.getCellData(1, COL_PASSWORD);
        excel.close();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        boolean result = loginPage.isDashboardVisible();

        // Screenshot — PASS or FAIL
        takeScreenshot("ValidLogin", result ? "PASS" : "FAIL");

        Assert.assertTrue(result,
            "Dashboard should be visible after valid login");
    }

    @Test(priority = 2, description = "Invalid password should show error message")
    public void testInvalidPassword() throws Exception {
        ExcelUtils excel = new ExcelUtils(EXCEL_PATH, SHEET_NAME);
        String username = excel.getCellData(2, COL_USERNAME);
        String password = excel.getCellData(2, COL_PASSWORD);
        excel.close();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String error = loginPage.getErrorMessage();
        boolean result = !error.isEmpty();

        // Screenshot — PASS or FAIL
        takeScreenshot("InvalidPassword", result ? "PASS" : "FAIL");

        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for invalid password");
    }

    @Test(priority = 3, description = "Empty credentials should show error message")
    public void testEmptyCredentials() throws Exception {
        ExcelUtils excel = new ExcelUtils(EXCEL_PATH, SHEET_NAME);
        String username = excel.getCellData(3, COL_USERNAME);
        String password = excel.getCellData(3, COL_PASSWORD);
        excel.close();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String error = loginPage.getErrorMessage();
        boolean result = !error.isEmpty();

        // Screenshot — PASS or FAIL
        takeScreenshot("EmptyCredentials", result ? "PASS" : "FAIL");

        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for empty credentials");
    }

    @Test(priority = 4, description = "Invalid username should show error message")
    public void testInvalidUsername() throws Exception {
        ExcelUtils excel = new ExcelUtils(EXCEL_PATH, SHEET_NAME);
        String username = excel.getCellData(4, COL_USERNAME);
        String password = excel.getCellData(4, COL_PASSWORD);
        excel.close();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String error = loginPage.getErrorMessage();
        boolean result = !error.isEmpty();

        // Screenshot — PASS or FAIL
        takeScreenshot("InvalidUsername", result ? "PASS" : "FAIL");

        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for invalid username");
    }

    @Test(priority = 5, description = "Invalid credentials should show error message")
    public void testInvalidCredentials() throws Exception {
        ExcelUtils excel = new ExcelUtils(EXCEL_PATH, SHEET_NAME);
        String username = excel.getCellData(5, COL_USERNAME);
        String password = excel.getCellData(5, COL_PASSWORD);
        excel.close();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String error = loginPage.getErrorMessage();
        boolean result = !error.isEmpty();

        // Screenshot — PASS or FAIL
        takeScreenshot("InvalidCredentials", result ? "PASS" : "FAIL");

        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for invalid credentials");
    }

    @Test(priority = 6, description = "SQL Injection does not work here")
    public void testSQLInjection() throws Exception {
        ExcelUtils excel = new ExcelUtils(EXCEL_PATH, SHEET_NAME);
        String username = excel.getCellData(6, COL_USERNAME);
        String password = excel.getCellData(6, COL_PASSWORD);
        excel.close();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String error = loginPage.getErrorMessage();
        boolean result = !error.isEmpty();

        // Screenshot — PASS or FAIL
        takeScreenshot("SQLInjection", result ? "PASS" : "FAIL");

        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for invalid credentials");
    }
    
}
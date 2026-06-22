package Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Pages.InventoryPage;
import Pages.LoginPage;
import Utils.ExcelUtils;

public class LoginTest extends BaseTest {
	@DataProvider(name = "loginData")
    public Object[][] getData() throws IOException {
        return ExcelUtils.getdata("src/test/resources/testdata/LoginTestData.xlsx", "Sheet1");
    }

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = loginPage.loginWithValidCredentials("standard_user", "secret_sauce");
        Assert.assertEquals(inventoryPage.GetTitleText(), "Products");
    }

    @Test(dataProvider = "loginData")
    public void testInvalidLoginData(String user, String pass) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginWithInvalidCredentials(user, pass);
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Epic sadface"));
    }

}

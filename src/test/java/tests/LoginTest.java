package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductListPage;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
                {"standard_user", "secret_sauce", "success"},
                {"locked_out_user", "secret_sauce", "locked"},
                {"", "", "empty"}
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username, String password, String scenario) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if (scenario.equals("success")) {
            ProductListPage productPage = new ProductListPage(driver);
            Assert.assertTrue(productPage.isTitleDisplayed(), "Login Failed for valid user");
        } else if (scenario.equals("locked")) {
            Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"), "Error message not found");
        } else if (scenario.equals("empty")) {
            Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"), "Empty fields validation failed");
        }
    }
}

package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductListPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductSortingByPrice() {
        LoginPage loginPage = new LoginPage(driver);
        // Login inside the test before verifying products
        loginPage.login("standard_user", "secret_sauce");

        ProductListPage productPage = new ProductListPage(driver);
        productPage.sortProductsByPriceLowToHigh();

        String price = productPage.getFirstProductPrice();
        Assert.assertEquals(price, "$7.99", "Sorting by low to high price failed");
    }
}

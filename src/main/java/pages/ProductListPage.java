package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ProductListPage extends BasePage {

    private By titleText = By.cssSelector(".title");
    private By sortDropdown = By.className("product_sort_container");
    private By firstProductPrice = By.cssSelector(".inventory_item:nth-child(1) .inventory_item_price");

    public ProductListPage(WebDriver driver) {
        super(driver);
    }

    public boolean isTitleDisplayed() {
        waitForElementToBeVisible(driver.findElement(titleText));
        return driver.findElement(titleText).isDisplayed();
    }

    public void sortProductsByPriceLowToHigh() {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByValue("lohi");
    }

    public String getFirstProductPrice() {
        return driver.findElement(firstProductPrice).getText();
    }
}

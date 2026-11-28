package com.belal.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    private final WebDriver driver;
    private final By title = By.cssSelector(".title");
    private final By firstAddButton = By.cssSelector(".inventory_item button");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded() {
        return driver.findElement(title).getText().equals("Products");
    }

    public InventoryPage addFirstItemToCart() {
        driver.findElement(firstAddButton).click();
        return this;
    }

    public int cartCount() {
        var badges = driver.findElements(cartBadge);
        return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText());
    }
}

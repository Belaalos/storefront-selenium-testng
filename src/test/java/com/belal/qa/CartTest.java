package com.belal.qa;

import com.belal.qa.pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CartTest extends BaseTest {

    @Test
    public void addingAnItemUpdatesTheCartBadge() {
        var inventory = new LoginPage(driver).open().loginAs("standard_user", "secret_sauce");
        assertEquals(inventory.cartCount(), 0);
        inventory.addFirstItemToCart();
        assertEquals(inventory.cartCountAfterUpdate(), 1);
    }
}

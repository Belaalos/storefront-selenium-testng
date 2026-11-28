package com.belal.qa;

import com.belal.qa.pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void standardUserCanLogIn() {
        var inventory = new LoginPage(driver).open().loginAs("standard_user", "secret_sauce");
        assertTrue(inventory.isLoaded(), "Products page should load after login");
    }

    @Test
    public void lockedOutUserSeesAnError() {
        var login = new LoginPage(driver).open();
        login.loginAs("locked_out_user", "secret_sauce");
        assertTrue(login.errorText().contains("locked out"),
                "Locked out user should see an error message");
    }
}

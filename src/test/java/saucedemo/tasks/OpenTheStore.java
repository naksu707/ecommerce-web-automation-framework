package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import saucedemo.ui.InventoryPage;
import saucedemo.ui.LoginPage;

public final class OpenTheStore {

    private OpenTheStore() {
    }

    public static Performable loginPage() {
        return Task.where("{0} opens the store",
                Open.browserOn().the(LoginPage.class));
    }

    /** Goes straight to the products page by its address, without using the login form. */
    public static Performable productsPageDirectly() {
        return Task.where("{0} opens the products page by its address",
                Open.browserOn().the(InventoryPage.class));
    }
}

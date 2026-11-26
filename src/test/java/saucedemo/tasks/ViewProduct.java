package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static saucedemo.ui.InventoryPage.PRODUCT_NAME;
import static saucedemo.ui.InventoryPage.TITLE;
import static saucedemo.ui.ProductDetailsPage.BACK_BUTTON;

public final class ViewProduct {

    private ViewProduct() {
    }

    /** Opens the details of a product by clicking its name in the products list. */
    public static Performable named(String name) {
        return Task.where("{0} opens the details of " + name,
                Click.on(PRODUCT_NAME.of(name)),
                WaitUntil.the(BACK_BUTTON, isVisible()).forNoMoreThan(10).seconds());
    }

    public static Performable backToProducts() {
        return Task.where("{0} goes back to the products",
                Click.on(BACK_BUTTON),
                WaitUntil.the(TITLE, isVisible()).forNoMoreThan(10).seconds());
    }
}

package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import saucedemo.ui.ProductButtons;

public final class RemoveFromCart {

    private RemoveFromCart() {
    }

    /** Works on the products page and in the cart: the "Remove" button has the same id in both. */
    public static Performable theProduct(String name) {
        return Task.where("{0} removes " + name + " from the cart",
                Click.on(ProductButtons.remove(name)));
    }
}

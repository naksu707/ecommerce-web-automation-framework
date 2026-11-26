package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import saucedemo.ui.ProductButtons;

import java.util.List;

public final class AddToCart {

    private AddToCart() {
    }

    public static Performable theProduct(String name) {
        return Task.where("{0} adds " + name + " to the cart",
                Click.on(ProductButtons.addToCart(name)));
    }

    public static Performable theProducts(List<String> names) {
        Performable[] clicks = names.stream()
                .map(name -> Click.on(ProductButtons.addToCart(name)))
                .toArray(Performable[]::new);
        return Task.where("{0} adds " + names + " to the cart", clicks);
    }
}

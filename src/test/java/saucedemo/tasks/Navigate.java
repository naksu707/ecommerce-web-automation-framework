package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static saucedemo.ui.CartPage.CONTINUE_SHOPPING;
import static saucedemo.ui.Header.CART_LINK;
import static saucedemo.ui.InventoryPage.SORT_OPTIONS;
import static saucedemo.ui.NavigationMenu.OPEN_BUTTON;
import static saucedemo.ui.NavigationMenu.RESET_APP_STATE_LINK;

public final class Navigate {

    private Navigate() {
    }

    public static Performable toTheCart() {
        return Task.where("{0} opens the cart",
                Click.on(CART_LINK),
                WaitUntil.the(CONTINUE_SHOPPING, isVisible()).forNoMoreThan(10).seconds());
    }

    public static Performable backToShopping() {
        return Task.where("{0} continues shopping",
                Click.on(CONTINUE_SHOPPING),
                WaitUntil.the(SORT_OPTIONS, isVisible()).forNoMoreThan(10).seconds());
    }

    public static Performable resetTheAppState() {
        return Task.where("{0} resets the app state from the menu",
                Click.on(OPEN_BUTTON),
                Click.on(RESET_APP_STATE_LINK));
    }
}

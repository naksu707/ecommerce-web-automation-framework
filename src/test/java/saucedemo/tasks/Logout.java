package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static saucedemo.ui.NavigationMenu.LOGOUT_LINK;
import static saucedemo.ui.NavigationMenu.OPEN_BUTTON;

public final class Logout {

    private Logout() {
    }

    public static Performable fromTheMenu() {
        return Task.where("{0} logs out from the menu",
                Click.on(OPEN_BUTTON),
                Click.on(LOGOUT_LINK));
    }
}

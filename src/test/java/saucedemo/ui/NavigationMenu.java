package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/** Side menu available on every page after logging in. */
public final class NavigationMenu {

    public static final Target OPEN_BUTTON = Target.the("open menu button").locatedBy("#react-burger-menu-btn");
    public static final Target RESET_APP_STATE_LINK = Target.the("reset app state link").locatedBy("#reset_sidebar_link");
    public static final Target LOGOUT_LINK = Target.the("logout link").locatedBy("#logout_sidebar_link");

    private NavigationMenu() {
    }
}

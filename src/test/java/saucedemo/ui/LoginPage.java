package saucedemo.ui;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

/** Login page: the store's home page. */
@DefaultUrl("https://www.saucedemo.com/")
public class LoginPage extends PageObject {

    public static final Target USERNAME = Target.the("username field").locatedBy("[data-test='username']");
    public static final Target PASSWORD = Target.the("password field").locatedBy("[data-test='password']");
    public static final Target LOGIN_BUTTON = Target.the("login button").locatedBy("[data-test='login-button']");
    public static final Target ERROR_MESSAGE = Target.the("login error message").locatedBy("[data-test='error']");
}

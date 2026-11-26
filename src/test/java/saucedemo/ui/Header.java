package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/** Header shown on every page after logging in. */
public final class Header {

    public static final Target CART_LINK = Target.the("shopping cart icon").locatedBy("[data-test='shopping-cart-link']");
    public static final Target CART_BADGE = Target.the("cart badge").locatedBy("[data-test='shopping-cart-badge']");

    private Header() {
    }
}

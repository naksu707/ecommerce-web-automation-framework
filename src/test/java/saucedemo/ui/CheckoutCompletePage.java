package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/** Checkout, last page: "Complete!". */
public final class CheckoutCompletePage {

    public static final Target HEADER = Target.the("confirmation header").locatedBy("[data-test='complete-header']");
    public static final Target BACK_HOME = Target.the("back home button").locatedBy("[data-test='back-to-products']");

    private CheckoutCompletePage() {
    }
}

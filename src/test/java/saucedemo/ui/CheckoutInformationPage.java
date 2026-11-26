package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/** Checkout, step one: "Your Information". */
public final class CheckoutInformationPage {

    public static final Target FIRST_NAME = Target.the("first name field").locatedBy("[data-test='firstName']");
    public static final Target LAST_NAME = Target.the("last name field").locatedBy("[data-test='lastName']");
    public static final Target POSTAL_CODE = Target.the("postal code field").locatedBy("[data-test='postalCode']");
    public static final Target CONTINUE = Target.the("continue button").locatedBy("[data-test='continue']");
    public static final Target CANCEL = Target.the("cancel button").locatedBy("[data-test='cancel']");
    public static final Target ERROR_MESSAGE = Target.the("checkout error message").locatedBy("[data-test='error']");

    private CheckoutInformationPage() {
    }
}

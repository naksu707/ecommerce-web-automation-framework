package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import saucedemo.models.Customer;

import java.util.ArrayList;
import java.util.List;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static saucedemo.ui.CartPage.CHECKOUT;
import static saucedemo.ui.CheckoutCompletePage.BACK_HOME;
import static saucedemo.ui.CheckoutInformationPage.CONTINUE;
import static saucedemo.ui.CheckoutInformationPage.FIRST_NAME;
import static saucedemo.ui.CheckoutInformationPage.LAST_NAME;
import static saucedemo.ui.CheckoutInformationPage.POSTAL_CODE;
import static saucedemo.ui.CheckoutOverviewPage.FINISH;
import static saucedemo.ui.InventoryPage.SORT_OPTIONS;

/** The steps of the checkout, from the cart to the confirmation. */
public final class Checkout {

    private Checkout() {
    }

    /** From the cart page, starts the checkout. */
    public static Performable start() {
        return Task.where("{0} starts the checkout",
                Click.on(CHECKOUT),
                WaitUntil.the(FIRST_NAME, isVisible()).forNoMoreThan(10).seconds());
    }

    /** Fills in the customer details and continues; an empty value leaves that field blank. */
    public static Performable withDetails(Customer customer) {
        List<Performable> steps = new ArrayList<>();
        addIfNotEmpty(steps, customer.firstName(), Enter.theValue(customer.firstName()).into(FIRST_NAME));
        addIfNotEmpty(steps, customer.lastName(), Enter.theValue(customer.lastName()).into(LAST_NAME));
        addIfNotEmpty(steps, customer.postalCode(), Enter.theValue(customer.postalCode()).into(POSTAL_CODE));
        steps.add(Click.on(CONTINUE));
        return Task.where("{0} enters the customer details and continues", steps.toArray(new Performable[0]));
    }

    public static Performable finish() {
        return Task.where("{0} finishes the order", Click.on(FINISH));
    }

    public static Performable backHome() {
        return Task.where("{0} goes back home",
                Click.on(BACK_HOME),
                WaitUntil.the(SORT_OPTIONS, isVisible()).forNoMoreThan(10).seconds());
    }

    /** The whole purchase: add the products, open the cart, check out with the details and finish. */
    public static Performable purchaseOf(List<String> products, Customer customer) {
        return Task.where("{0} buys " + products,
                AddToCart.theProducts(products),
                Navigate.toTheCart(),
                start(),
                withDetails(customer),
                finish());
    }

    private static void addIfNotEmpty(List<Performable> steps, String value, Performable enter) {
        if (!value.isEmpty()) {
            steps.add(enter);
        }
    }
}

package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import saucedemo.ui.CheckoutInformationPage;
import saucedemo.ui.CheckoutOverviewPage;

public final class CancelCheckout {

    private CancelCheckout() {
    }

    public static Performable fromTheInformationStep() {
        return Task.where("{0} cancels the checkout on the information step", Click.on(CheckoutInformationPage.CANCEL));
    }

    public static Performable fromTheOverview() {
        return Task.where("{0} cancels the checkout on the overview", Click.on(CheckoutOverviewPage.CANCEL));
    }
}

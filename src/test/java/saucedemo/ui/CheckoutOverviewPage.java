package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/** Checkout, step two: "Overview", with the products and the price total. */
public final class CheckoutOverviewPage {

    public static final Target ITEM_NAMES = Target.the("products in the order")
            .locatedBy("[data-test='cart-list'] [data-test='inventory-item-name']");
    public static final Target ITEM_PRICES = Target.the("prices in the order")
            .locatedBy("[data-test='cart-list'] [data-test='inventory-item-price']");
    public static final Target ITEM_TOTAL = Target.the("item total").locatedBy("[data-test='subtotal-label']");
    public static final Target TAX = Target.the("tax").locatedBy("[data-test='tax-label']");
    public static final Target TOTAL = Target.the("total").locatedBy("[data-test='total-label']");
    public static final Target FINISH = Target.the("finish button").locatedBy("[data-test='finish']");
    public static final Target CANCEL = Target.the("cancel button").locatedBy("[data-test='cancel']");

    private CheckoutOverviewPage() {
    }
}

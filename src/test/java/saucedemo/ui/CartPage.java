package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/** "Your Cart" page. */
public final class CartPage {

    public static final Target ITEMS = Target.the("cart items").locatedBy("[data-test='cart-list'] [data-test='inventory-item']");
    public static final Target ITEM_NAMES = Target.the("names in the cart")
            .locatedBy("[data-test='cart-list'] [data-test='inventory-item-name']");

    public static final Target PRICE_OF = Target.the("price of {0} in the cart")
            .locatedBy("//div[@data-test='cart-list']//div[@data-test='inventory-item']"
                    + "[.//div[@data-test='inventory-item-name' and normalize-space()='{0}']]"
                    + "//div[@data-test='inventory-item-price']");
    public static final Target QUANTITY_OF = Target.the("quantity of {0} in the cart")
            .locatedBy("//div[@data-test='cart-list']//div[@data-test='inventory-item']"
                    + "[.//div[@data-test='inventory-item-name' and normalize-space()='{0}']]"
                    + "//div[@data-test='item-quantity']");

    public static final Target CONTINUE_SHOPPING = Target.the("continue shopping button").locatedBy("[data-test='continue-shopping']");
    public static final Target CHECKOUT = Target.the("checkout button").locatedBy("[data-test='checkout']");

    private CartPage() {
    }
}

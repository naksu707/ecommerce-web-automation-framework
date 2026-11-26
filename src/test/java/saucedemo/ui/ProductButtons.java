package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * "Add to cart" and "Remove" buttons of a product. Their data-test id is built from the product name,
 * for example "add-to-cart-sauce-labs-backpack", and is the same on the products page and in the cart.
 */
public final class ProductButtons {

    private static final Target ADD = Target.the("add to cart button of {0}").locatedBy("[data-test='add-to-cart-{0}']");
    private static final Target REMOVE = Target.the("remove button of {0}").locatedBy("[data-test='remove-{0}']");

    /** The button shown next to a product in the products list, whatever its label. */
    private static final Target BUTTON_IN_LIST = Target.the("cart button of {0}")
            .locatedBy("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and normalize-space()='{0}']]//button");

    private ProductButtons() {
    }

    public static Target addToCart(String productName) {
        return ADD.of(slug(productName));
    }

    public static Target remove(String productName) {
        return REMOVE.of(slug(productName));
    }

    public static Target inTheList(String productName) {
        return BUTTON_IN_LIST.of(productName);
    }

    /** "Sauce Labs Backpack" becomes "sauce-labs-backpack", as the store does. */
    static String slug(String productName) {
        return productName.replaceAll("\\s+", "-").toLowerCase();
    }
}

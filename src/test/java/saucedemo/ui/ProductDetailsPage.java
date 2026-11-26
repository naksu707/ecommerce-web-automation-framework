package saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/** Details of one product (inventory-item.html?id=...). */
public final class ProductDetailsPage {

    public static final Target BACK_BUTTON = Target.the("back to products button")
            .locatedBy("[data-test='back-to-products']");
    public static final Target NAME = Target.the("product name").locatedBy("[data-test='inventory-item-name']");
    public static final Target DESCRIPTION = Target.the("product description").locatedBy("[data-test='inventory-item-desc']");
    public static final Target PRICE = Target.the("product price").locatedBy("[data-test='inventory-item-price']");

    private ProductDetailsPage() {
    }
}

package saucedemo.ui;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

/** Products page, shown after a successful login. */
@DefaultUrl("https://www.saucedemo.com/inventory.html")
public class InventoryPage extends PageObject {

    public static final Target TITLE = Target.the("page title").locatedBy("[data-test='title']");

    public static final Target SORT_OPTIONS = Target.the("sort drop-down")
            .locatedBy("[data-test='product-sort-container']");

    public static final Target PRODUCT_NAMES = Target.the("product names")
            .locatedBy("[data-test='inventory-item'] [data-test='inventory-item-name']");
    public static final Target PRODUCT_PRICES = Target.the("product prices")
            .locatedBy("[data-test='inventory-item'] [data-test='inventory-item-price']");
    public static final Target PRODUCT_IMAGES = Target.the("product images")
            .locatedBy("[data-test='inventory-item'] img.inventory_item_img");

    /** Name link of one product, by its exact name. */
    public static final Target PRODUCT_NAME = Target.the("name of {0}")
            .locatedBy("//div[@data-test='inventory-item-name' and normalize-space()='{0}']");

    /** Price of one product, by its exact name. */
    public static final Target PRICE_OF = Target.the("price of {0}")
            .locatedBy("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and normalize-space()='{0}']]"
                    + "//div[@data-test='inventory-item-price']");
}

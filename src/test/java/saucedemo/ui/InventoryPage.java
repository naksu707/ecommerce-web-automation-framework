package saucedemo.ui;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

/** Products page, shown after a successful login. */
@DefaultUrl("https://www.saucedemo.com/inventory.html")
public class InventoryPage extends PageObject {

    public static final Target TITLE = Target.the("page title").locatedBy("[data-test='title']");
}

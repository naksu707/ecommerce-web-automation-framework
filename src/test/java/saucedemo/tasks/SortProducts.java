package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import saucedemo.models.SortOrder;

import static saucedemo.ui.InventoryPage.SORT_OPTIONS;

public final class SortProducts {

    private SortProducts() {
    }

    public static Performable by(SortOrder order) {
        return Task.where("{0} sorts the products by " + order.optionText(),
                SelectFromOptions.byVisibleText(order.optionText()).from(SORT_OPTIONS));
    }
}

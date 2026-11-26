package saucedemo.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import saucedemo.ui.CartPage;
import saucedemo.ui.Header;
import saucedemo.ui.ProductButtons;

import java.util.ArrayList;
import java.util.List;

/** What the cart shows: the badge in the header and the items on the cart page. */
public final class TheCart {

    private TheCart() {
    }

    /** Number on the cart icon; 0 when the badge is not shown. */
    public static Question<Integer> badgeCount() {
        return Question.about("the number on the cart badge")
                .answeredBy(actor -> {
                    List<WebElementFacade> badges = Header.CART_BADGE.resolveAllFor(actor);
                    return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText().trim());
                });
    }

    public static Question<List<String>> itemNames() {
        return Question.about("the products in the cart")
                .answeredBy(actor -> new ArrayList<>(Text.ofEach(CartPage.ITEM_NAMES).answeredBy(actor)));
    }

    public static Question<String> priceOf(String name) {
        return Question.about("the price of " + name + " in the cart")
                .answeredBy(actor -> Text.of(CartPage.PRICE_OF.of(name)).answeredBy(actor));
    }

    public static Question<String> quantityOf(String name) {
        return Question.about("the quantity of " + name + " in the cart")
                .answeredBy(actor -> Text.of(CartPage.QUANTITY_OF.of(name)).answeredBy(actor));
    }

    /** Label of the button next to a product in the products list: "Add to cart" or "Remove". */
    public static Question<String> buttonLabelOf(String name) {
        return Question.about("the button of " + name)
                .answeredBy(actor -> Text.of(ProductButtons.inTheList(name)).answeredBy(actor));
    }
}

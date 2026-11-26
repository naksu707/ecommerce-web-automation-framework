package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Attribute;
import net.serenitybdd.screenplay.questions.Text;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static saucedemo.ui.InventoryPage.PRICE_OF;
import static saucedemo.ui.InventoryPage.PRODUCT_IMAGES;
import static saucedemo.ui.InventoryPage.PRODUCT_NAMES;
import static saucedemo.ui.InventoryPage.PRODUCT_PRICES;

/** What the products page shows, in the order it is shown. */
public final class ProductList {

    private ProductList() {
    }

    public static Question<List<String>> names() {
        return Question.about("the product names")
                .answeredBy(actor -> new ArrayList<>(Text.ofEach(PRODUCT_NAMES).answeredBy(actor)));
    }

    /** Prices as numbers: "$29.99" becomes 29.99. */
    public static Question<List<BigDecimal>> prices() {
        return Question.about("the product prices")
                .answeredBy(actor -> Text.ofEach(PRODUCT_PRICES).answeredBy(actor).stream()
                        .map(ProductList::amount)
                        .toList());
    }

    /** Address (src) of every product image. */
    public static Question<Collection<String>> imageAddresses() {
        return Question.about("the product image addresses")
                .answeredBy(actor -> Attribute.ofEach(PRODUCT_IMAGES, "src").answeredBy(actor));
    }

    /** Price shown for one product, as text, for example "$29.99". */
    public static Question<String> priceOf(String name) {
        return Question.about("the price of " + name)
                .answeredBy(actor -> Text.of(PRICE_OF.of(name)).answeredBy(actor));
    }

    static BigDecimal amount(String price) {
        return new BigDecimal(price.replace("$", "").trim());
    }
}

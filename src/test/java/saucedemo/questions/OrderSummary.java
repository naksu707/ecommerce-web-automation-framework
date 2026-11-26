package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import saucedemo.ui.CheckoutCompletePage;
import saucedemo.ui.CheckoutInformationPage;
import saucedemo.ui.CheckoutOverviewPage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** What the checkout pages show: the products and totals of the overview, the errors and the confirmation. */
public final class OrderSummary {

    private OrderSummary() {
    }

    public static Question<List<String>> itemNames() {
        return Question.about("the products in the order")
                .answeredBy(actor -> new ArrayList<>(Text.ofEach(CheckoutOverviewPage.ITEM_NAMES).answeredBy(actor)));
    }

    public static Question<List<BigDecimal>> itemPrices() {
        return Question.about("the prices in the order")
                .answeredBy(actor -> Text.ofEach(CheckoutOverviewPage.ITEM_PRICES).answeredBy(actor).stream()
                        .map(OrderSummary::amountIn)
                        .toList());
    }

    /** Full text, for example "Item total: $29.99". */
    public static Question<String> itemTotalText() {
        return Question.about("the item total").answeredBy(actor -> Text.of(CheckoutOverviewPage.ITEM_TOTAL).answeredBy(actor));
    }

    public static Question<String> taxText() {
        return Question.about("the tax").answeredBy(actor -> Text.of(CheckoutOverviewPage.TAX).answeredBy(actor));
    }

    public static Question<String> totalText() {
        return Question.about("the total").answeredBy(actor -> Text.of(CheckoutOverviewPage.TOTAL).answeredBy(actor));
    }

    public static Question<String> error() {
        return Question.about("the checkout error message")
                .answeredBy(actor -> Text.of(CheckoutInformationPage.ERROR_MESSAGE).answeredBy(actor));
    }

    public static Question<String> confirmation() {
        return Question.about("the order confirmation")
                .answeredBy(actor -> Text.of(CheckoutCompletePage.HEADER).answeredBy(actor));
    }

    /** The amount after the "$" sign: "Tax: $2.40" becomes 2.40. */
    public static BigDecimal amountIn(String text) {
        return new BigDecimal(text.substring(text.indexOf('$') + 1).trim());
    }
}

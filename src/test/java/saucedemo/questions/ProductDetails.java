package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import saucedemo.ui.ProductDetailsPage;

/** What the details page of a product shows. */
public final class ProductDetails {

    private ProductDetails() {
    }

    public static Question<String> name() {
        return Question.about("the product name on its details page")
                .answeredBy(actor -> Text.of(ProductDetailsPage.NAME).answeredBy(actor));
    }

    public static Question<String> price() {
        return Question.about("the product price on its details page")
                .answeredBy(actor -> Text.of(ProductDetailsPage.PRICE).answeredBy(actor));
    }

    public static Question<String> description() {
        return Question.about("the product description on its details page")
                .answeredBy(actor -> Text.of(ProductDetailsPage.DESCRIPTION).answeredBy(actor));
    }
}

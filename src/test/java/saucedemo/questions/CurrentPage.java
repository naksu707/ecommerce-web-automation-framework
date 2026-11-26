package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import saucedemo.ui.InventoryPage;

public final class CurrentPage {

    private CurrentPage() {
    }

    /** Title shown in the header of the pages after login, for example "Products". */
    public static Question<String> title() {
        return Question.about("the page title")
                .answeredBy(actor -> Text.of(InventoryPage.TITLE).answeredBy(actor));
    }
}

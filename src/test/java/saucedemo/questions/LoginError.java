package saucedemo.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import saucedemo.ui.LoginPage;

public final class LoginError {

    private LoginError() {
    }

    /** Text of the error shown above the login button. */
    public static Question<String> message() {
        return Question.about("the login error message")
                .answeredBy(actor -> Text.of(LoginPage.ERROR_MESSAGE).answeredBy(actor));
    }
}

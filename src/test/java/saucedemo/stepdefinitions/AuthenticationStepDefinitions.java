package saucedemo.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.page.TheWebPage;
import net.serenitybdd.screenplay.waits.WaitUntil;
import saucedemo.models.DemoUser;
import saucedemo.questions.CurrentPage;
import saucedemo.questions.LoginError;
import saucedemo.tasks.Login;
import saucedemo.tasks.Logout;
import saucedemo.tasks.OpenTheStore;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static saucedemo.ui.InventoryPage.TITLE;
import static saucedemo.ui.LoginPage.ERROR_MESSAGE;
import static saucedemo.ui.LoginPage.LOGIN_BUTTON;

public class AuthenticationStepDefinitions {

    @Given("{actor} is on the store login page")
    public void onTheLoginPage(Actor actor) {
        actor.wasAbleTo(OpenTheStore.loginPage());
    }

    @Given("{actor} has logged in as {string}")
    public void hasLoggedIn(Actor actor, String username) {
        actor.wasAbleTo(
                OpenTheStore.loginPage(),
                Login.as(DemoUser.withUsername(username)),
                WaitUntil.the(TITLE, isVisible()).forNoMoreThan(15).seconds());
    }

    @When("{actor} logs in as {string}")
    public void logsInAs(Actor actor, String username) {
        actor.attemptsTo(Login.as(DemoUser.withUsername(username)));
    }

    @When("{actor} logs in with username {string} and password {string}")
    public void logsInWith(Actor actor, String username, String password) {
        actor.attemptsTo(Login.withCredentials(username, password));
    }

    @When("{actor} logs out")
    public void logsOut(Actor actor) {
        actor.attemptsTo(Logout.fromTheMenu());
    }

    @When("{actor} opens the products page by its address")
    public void opensTheProductsPageDirectly(Actor actor) {
        actor.attemptsTo(OpenTheStore.productsPageDirectly());
    }

    @Then("{actor} should see the products page")
    public void shouldSeeTheProductsPage(Actor actor) {
        actor.attemptsTo(
                // performance_glitch_user takes a few seconds to log in on purpose
                WaitUntil.the(TITLE, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(CurrentPage.title()).isEqualTo("Products"),
                Ensure.that(TheWebPage.currentUrl()).endsWith("/inventory.html"));
    }

    @Then("{actor} should see the error {string}")
    public void shouldSeeTheError(Actor actor, String message) {
        actor.attemptsTo(
                WaitUntil.the(ERROR_MESSAGE, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(LoginError.message()).isEqualTo(message),
                Ensure.that(TITLE).isNotDisplayed());
    }

    @Then("{actor} should see the login form")
    public void shouldSeeTheLoginForm(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(LOGIN_BUTTON, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(LOGIN_BUTTON).isDisplayed(),
                Ensure.that(TITLE).isNotDisplayed());
    }
}

package saucedemo.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import saucedemo.models.Customer;
import saucedemo.questions.OrderSummary;
import saucedemo.tasks.AddToCart;
import saucedemo.tasks.CancelCheckout;
import saucedemo.tasks.Checkout;
import saucedemo.tasks.Navigate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.toList;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static saucedemo.ui.CheckoutCompletePage.HEADER;
import static saucedemo.ui.CheckoutInformationPage.ERROR_MESSAGE;
import static saucedemo.ui.CheckoutOverviewPage.FINISH;

public class CheckoutStepDefinitions {

    private static final BigDecimal TAX_RATE = new BigDecimal("0.08");

    @Given("{actor} has these products in the cart:")
    public void hasTheseProductsInTheCart(Actor actor, List<String> products) {
        actor.wasAbleTo(AddToCart.theProducts(products), Navigate.toTheCart());
    }

    @When("{actor} starts the checkout")
    public void startsTheCheckout(Actor actor) {
        actor.attemptsTo(Checkout.start());
    }

    @When("{actor} enters the customer details {string}, {string} and {string}")
    public void entersTheCustomerDetails(Actor actor, String firstName, String lastName, String postalCode) {
        actor.attemptsTo(Checkout.withDetails(new Customer(firstName, lastName, postalCode)));
    }

    @When("{actor} enters valid customer details")
    public void entersValidCustomerDetails(Actor actor) {
        actor.attemptsTo(Checkout.withDetails(Customer.aValidCustomer()));
    }

    @When("{actor} finishes the order")
    public void finishesTheOrder(Actor actor) {
        actor.attemptsTo(Checkout.finish());
    }

    @When("{actor} buys {string} with valid customer details")
    public void buysWithValidDetails(Actor actor, String product) {
        actor.attemptsTo(Checkout.purchaseOf(List.of(product), Customer.aValidCustomer()));
    }

    @When("{actor} goes back home")
    public void goesBackHome(Actor actor) {
        actor.attemptsTo(Checkout.backHome());
    }

    @When("{actor} cancels the checkout on the information step")
    public void cancelsOnTheInformationStep(Actor actor) {
        actor.attemptsTo(CancelCheckout.fromTheInformationStep());
    }

    @When("{actor} cancels the checkout on the overview")
    public void cancelsOnTheOverview(Actor actor) {
        actor.attemptsTo(CancelCheckout.fromTheOverview());
    }

    @Then("{actor} should see the order overview")
    public void shouldSeeTheOrderOverview(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(FINISH, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(FINISH).isDisplayed());
    }

    @Then("the order should list these products:")
    public void theOrderShouldList(List<Map<String, String>> products) {
        Actor actor = theActorInTheSpotlight();
        List<String> expected = products.stream().map(row -> row.get("name")).sorted().collect(toList());
        List<String> shown = new ArrayList<>(actor.asksFor(OrderSummary.itemNames()));
        shown.sort(Comparator.naturalOrder());
        actor.attemptsTo(Ensure.that(shown).isEqualTo(expected));
    }

    @Then("the order should show {string}, {string} and {string}")
    public void theOrderShouldShow(String itemTotal, String tax, String total) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(OrderSummary.itemTotalText()).isEqualTo(itemTotal),
                Ensure.that(OrderSummary.taxText()).isEqualTo(tax),
                Ensure.that(OrderSummary.totalText()).isEqualTo(total));
    }

    /** Item total = sum of the prices listed; tax = 8% of the item total; total = item total + tax. */
    @Then("the order totals should add up")
    public void theOrderTotalsShouldAddUp() {
        Actor actor = theActorInTheSpotlight();
        BigDecimal sum = actor.asksFor(OrderSummary.itemPrices()).stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal itemTotal = OrderSummary.amountIn(actor.asksFor(OrderSummary.itemTotalText()));
        BigDecimal tax = OrderSummary.amountIn(actor.asksFor(OrderSummary.taxText()));
        BigDecimal total = OrderSummary.amountIn(actor.asksFor(OrderSummary.totalText()));
        BigDecimal expectedTax = sum.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);

        // Compared as text, so an amount such as 59.980000000000004 is reported as it is shown
        actor.attemptsTo(
                Ensure.that(itemTotal.toPlainString()).isEqualTo(sum.toPlainString()),
                Ensure.that(tax.toPlainString()).isEqualTo(expectedTax.toPlainString()),
                Ensure.that(total.toPlainString()).isEqualTo(sum.add(expectedTax).toPlainString()));
    }

    @Then("{actor} should see the checkout error {string}")
    public void shouldSeeTheCheckoutError(Actor actor, String message) {
        actor.attemptsTo(
                WaitUntil.the(ERROR_MESSAGE, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(OrderSummary.error()).isEqualTo(message));
    }

    @Then("{actor} should see the order confirmation {string}")
    public void shouldSeeTheConfirmation(Actor actor, String message) {
        actor.attemptsTo(
                WaitUntil.the(HEADER, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(OrderSummary.confirmation()).isEqualTo(message));
    }
}

package saucedemo.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import saucedemo.questions.TheCart;
import saucedemo.tasks.AddToCart;
import saucedemo.tasks.Navigate;
import saucedemo.tasks.RemoveFromCart;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.toList;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CartStepDefinitions {

    @When("{actor} adds {string} to the cart")
    public void addsToTheCart(Actor actor, String product) {
        actor.attemptsTo(AddToCart.theProduct(product));
    }

    @When("{actor} adds these products to the cart:")
    public void addsTheseProducts(Actor actor, List<String> products) {
        actor.attemptsTo(AddToCart.theProducts(products));
    }

    @When("{actor} removes {string} from the cart")
    public void removesFromTheCart(Actor actor, String product) {
        actor.attemptsTo(RemoveFromCart.theProduct(product));
    }

    @When("{actor} opens the cart")
    public void opensTheCart(Actor actor) {
        actor.attemptsTo(Navigate.toTheCart());
    }

    @When("{actor} continues shopping")
    public void continuesShopping(Actor actor) {
        actor.attemptsTo(Navigate.backToShopping());
    }

    @When("{actor} resets the app state")
    public void resetsTheAppState(Actor actor) {
        actor.attemptsTo(Navigate.resetTheAppState());
    }

    @Then("the cart badge should show {int}")
    public void theCartBadgeShouldShow(int count) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(TheCart.badgeCount()).isEqualTo(count));
    }

    @Then("the cart badge should not be shown")
    public void theCartBadgeShouldNotBeShown() {
        theActorInTheSpotlight().attemptsTo(Ensure.that(TheCart.badgeCount()).isEqualTo(0));
    }

    @Then("the button of {string} should say {string}")
    public void theButtonShouldSay(String product, String label) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(TheCart.buttonLabelOf(product)).isEqualTo(label));
    }

    @Then("the cart should contain these products:")
    public void theCartShouldContain(List<Map<String, String>> products) {
        Actor actor = theActorInTheSpotlight();
        List<String> expected = products.stream().map(row -> row.get("name")).sorted().collect(toList());
        List<String> shown = new ArrayList<>(actor.asksFor(TheCart.itemNames()));
        shown.sort(Comparator.naturalOrder());

        actor.attemptsTo(Ensure.that(shown).isEqualTo(expected));
        for (Map<String, String> product : products) {
            actor.attemptsTo(
                    Ensure.that(TheCart.priceOf(product.get("name"))).isEqualTo("$" + product.get("price")),
                    Ensure.that(TheCart.quantityOf(product.get("name"))).isEqualTo("1"));
        }
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(Ensure.that(actor.asksFor(TheCart.itemNames())).hasSize(0));
    }
}

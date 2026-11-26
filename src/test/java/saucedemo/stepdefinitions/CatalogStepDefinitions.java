package saucedemo.stepdefinitions;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import saucedemo.models.Catalog;
import saucedemo.models.SortOrder;
import saucedemo.questions.ProductDetails;
import saucedemo.questions.ProductList;
import saucedemo.tasks.SortProducts;
import saucedemo.tasks.ViewProduct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.toList;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CatalogStepDefinitions {

    @ParameterType("name A to Z|name Z to A|price low to high|price high to low")
    public SortOrder sortOrder(String description) {
        return SortOrder.described(description);
    }

    @When("{actor} sorts the products by {sortOrder}")
    public void sortsTheProducts(Actor actor, SortOrder order) {
        actor.attemptsTo(SortProducts.by(order));
    }

    @When("{actor} opens the product {string}")
    public void opensTheProduct(Actor actor, String name) {
        actor.attemptsTo(ViewProduct.named(name));
    }

    @When("{actor} goes back to the products")
    public void goesBackToTheProducts(Actor actor) {
        actor.attemptsTo(ViewProduct.backToProducts());
    }

    /** Compares the products page with the catalog file src/test/resources/data/products.csv. */
    @Then("{actor} should see every product of the catalog with its price")
    public void shouldSeeTheCatalog(Actor actor) {
        Map<String, String> catalog = Catalog.pricesByName();
        List<String> expectedNames = catalog.keySet().stream().sorted().collect(toList());
        List<String> shownNames = new ArrayList<>(actor.asksFor(ProductList.names()));
        shownNames.sort(Comparator.naturalOrder());

        actor.attemptsTo(Ensure.that(shownNames).isEqualTo(expectedNames));
        catalog.forEach((name, price) ->
                actor.attemptsTo(Ensure.that(ProductList.priceOf(name)).isEqualTo("$" + price)));
    }

    @Then("the products should be listed by {sortOrder}")
    public void theProductsShouldBeListedBy(SortOrder order) {
        Actor actor = theActorInTheSpotlight();
        if (order.byPrice()) {
            List<BigDecimal> shown = actor.asksFor(ProductList.prices());
            List<BigDecimal> expected = new ArrayList<>(shown);
            expected.sort(order.descending() ? Comparator.reverseOrder() : Comparator.naturalOrder());
            actor.attemptsTo(Ensure.that(shown).isEqualTo(expected));
        } else {
            List<String> shown = actor.asksFor(ProductList.names());
            List<String> expected = new ArrayList<>(shown);
            expected.sort(order.descending() ? Comparator.reverseOrder() : Comparator.naturalOrder());
            actor.attemptsTo(Ensure.that(shown).isEqualTo(expected));
        }
    }

    @Then("{actor} should see the details of {string} with the price {string}")
    public void shouldSeeTheDetailsOf(Actor actor, String name, String price) {
        actor.attemptsTo(
                Ensure.that(ProductDetails.name()).isEqualTo(name),
                Ensure.that(ProductDetails.price()).isEqualTo(price),
                Ensure.that(ProductDetails.description()).isNotEmpty());
    }

    @Then("every product should show its own image")
    public void everyProductShouldShowItsOwnImage() {
        Actor actor = theActorInTheSpotlight();
        Collection<String> addresses = actor.asksFor(ProductList.imageAddresses());
        List<String> brokenImages = addresses.stream().filter(src -> src.contains("sl-404")).collect(toList());

        actor.attemptsTo(
                Ensure.that(new HashSet<>(addresses)).hasSize(addresses.size()),
                Ensure.that(brokenImages).hasSize(0));
    }
}

package saucedemo.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.util.Set;

public class ParameterDefinitions {

    private static final Set<String> PRONOUNS = Set.of("he", "she", "they");

    /** Every scenario gets a new stage; actors on it can browse the web with Serenity's managed driver. */
    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    /** "Maria" brings Maria on stage; "she" refers to the actor already in the spotlight. */
    @ParameterType("[A-Z][a-z]+|he|she|they")
    public Actor actor(String name) {
        return PRONOUNS.contains(name) ? OnStage.theActorInTheSpotlight() : OnStage.theActorCalled(name);
    }
}

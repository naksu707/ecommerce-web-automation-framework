package saucedemo.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import saucedemo.models.DemoUser;

import java.util.ArrayList;
import java.util.List;

import static saucedemo.ui.LoginPage.LOGIN_BUTTON;
import static saucedemo.ui.LoginPage.PASSWORD;
import static saucedemo.ui.LoginPage.USERNAME;

public final class Login {

    private Login() {
    }

    /** Logs in as one of the demo users, with the shared demo password. */
    public static Performable as(DemoUser user) {
        return withCredentials(user.username(), DemoUser.PASSWORD);
    }

    /** Fills in the form with any values; an empty value leaves that field blank. */
    public static Performable withCredentials(String username, String password) {
        List<Performable> steps = new ArrayList<>();
        if (!username.isEmpty()) {
            steps.add(Enter.theValue(username).into(USERNAME));
        }
        if (!password.isEmpty()) {
            steps.add(Enter.theValue(password).into(PASSWORD));
        }
        steps.add(Click.on(LOGIN_BUTTON));
        String who = username.isEmpty() ? "an empty username" : username;
        return Task.where("{0} logs in as " + who, steps.toArray(new Performable[0]));
    }
}

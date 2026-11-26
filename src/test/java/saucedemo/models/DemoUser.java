package saucedemo.models;

import java.util.Arrays;

/**
 * The demo users of Sauce Demo. Their names and the shared password are public:
 * the login page shows them, so they are test data, not real credentials.
 */
public enum DemoUser {

    STANDARD("standard_user"),
    LOCKED_OUT("locked_out_user"),
    PROBLEM("problem_user"),
    PERFORMANCE_GLITCH("performance_glitch_user"),
    ERROR("error_user"),
    VISUAL("visual_user");

    /** Password shared by every demo user. */
    public static final String PASSWORD = "secret_sauce";

    private final String username;

    DemoUser(String username) {
        this.username = username;
    }

    public String username() {
        return username;
    }

    /** Finds a demo user by the username used in the feature files, for example "standard_user". */
    public static DemoUser withUsername(String username) {
        return Arrays.stream(values())
                .filter(user -> user.username.equals(username))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown demo user: " + username));
    }
}

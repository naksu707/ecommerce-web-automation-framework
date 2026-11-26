package saucedemo.models;

import java.util.Arrays;

/** Sort options of the products page: the text shown in the drop-down and how the feature files name them. */
public enum SortOrder {

    NAME_A_TO_Z("Name (A to Z)", "name A to Z"),
    NAME_Z_TO_A("Name (Z to A)", "name Z to A"),
    PRICE_LOW_TO_HIGH("Price (low to high)", "price low to high"),
    PRICE_HIGH_TO_LOW("Price (high to low)", "price high to low");

    private final String optionText;
    private final String description;

    SortOrder(String optionText, String description) {
        this.optionText = optionText;
        this.description = description;
    }

    /** Visible text of the option in the drop-down. */
    public String optionText() {
        return optionText;
    }

    public boolean byPrice() {
        return this == PRICE_LOW_TO_HIGH || this == PRICE_HIGH_TO_LOW;
    }

    public boolean descending() {
        return this == NAME_Z_TO_A || this == PRICE_HIGH_TO_LOW;
    }

    /** Finds an order by the words used in the feature files, for example "price low to high". */
    public static SortOrder described(String description) {
        return Arrays.stream(values())
                .filter(order -> order.description.equals(description))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown sort order: " + description));
    }
}

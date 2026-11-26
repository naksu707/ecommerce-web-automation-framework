package saucedemo.models;

/** Personal details asked for in the first step of the checkout. */
public record Customer(String firstName, String lastName, String postalCode) {

    public static Customer aValidCustomer() {
        return new Customer("Maria", "Ospina", "76001");
    }
}

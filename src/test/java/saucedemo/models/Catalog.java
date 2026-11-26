package saucedemo.models;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The products of the store and their real prices, read from src/test/resources/data/products.csv.
 * The file is the single source of truth: if the store changes, only the file changes.
 */
public final class Catalog {

    private static final String FILE = "/data/products.csv";

    private Catalog() {
    }

    /** Product name to price as shown in the store, for example "Sauce Labs Backpack" to "29.99". */
    public static Map<String, String> pricesByName() {
        Map<String, String> prices = new LinkedHashMap<>();
        try (InputStream in = Catalog.class.getResourceAsStream(FILE)) {
            if (in == null) {
                throw new IllegalStateException("Test data file not found on the classpath: " + FILE);
            }
            BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            reader.lines()
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .forEach(line -> {
                        int comma = line.lastIndexOf(',');
                        prices.put(line.substring(0, comma).trim(), line.substring(comma + 1).trim());
                    });
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + FILE, e);
        }
        return prices;
    }
}

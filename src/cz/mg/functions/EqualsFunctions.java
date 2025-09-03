package cz.mg.functions;

import cz.mg.annotations.classes.Static;
import cz.mg.annotations.requirement.Mandatory;

import java.util.Objects;

/**
 * Set of common equals functions.
 */
public @Static class EqualsFunctions {
    public static @Mandatory <T> EqualsFunction<T> EQUALS() {
        return Objects::equals;
    }

    public static @Mandatory <T> EqualsFunction<T> REFERENCE() {
        return (a, b) -> a == b;
    }
}

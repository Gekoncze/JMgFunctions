package cz.mg.functions;

import cz.mg.annotations.classes.Static;
import cz.mg.annotations.requirement.Mandatory;

import java.util.Objects;
import java.util.function.Predicate;

/**
 * Set of common predicates.
 */
public @Static class Predicates {
    public static @Mandatory <T> Predicate<T> NULL() {
        return Objects::isNull;
    }

    public static @Mandatory <T> Predicate<T> NOT_NULL() {
        return Objects::nonNull;
    }
}

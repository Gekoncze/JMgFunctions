package cz.mg.functions;

import cz.mg.annotations.classes.Static;
import cz.mg.annotations.requirement.Mandatory;

import java.util.Objects;

/**
 * Set of common predicates.
 */
public @Static class Predicates {
    public static @Mandatory <T> Predicate<T> ALL() {
        return t -> true;
    }

    public static @Mandatory <T> Predicate<T> NONE() {
        return t -> false;
    }

    public static @Mandatory <T> Predicate<T> NULL() {
        return Objects::isNull;
    }

    public static @Mandatory <T> Predicate<T> NOT_NULL() {
        return Objects::nonNull;
    }
}

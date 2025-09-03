package cz.mg.functions;

import cz.mg.annotations.classes.Functional;

/**
 * Function to match object with a predicate.
 * Returns true if given object matches predicate, false otherwise.
 * Nullability depends on the context.
 */
public @Functional interface Predicate<T> {
    boolean match(T object);
}

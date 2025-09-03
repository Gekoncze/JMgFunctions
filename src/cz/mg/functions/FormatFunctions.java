package cz.mg.functions;

import cz.mg.annotations.classes.Static;
import cz.mg.annotations.requirement.Mandatory;

/**
 * Set of common format functions.
 */
public @Static class FormatFunctions {
    public static @Mandatory <T> FormatFunction<T> TO_STRING() {
        return Object::toString;
    }
}

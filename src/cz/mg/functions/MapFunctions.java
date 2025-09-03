package cz.mg.functions;

import cz.mg.annotations.classes.Static;
import cz.mg.annotations.requirement.Mandatory;

/**
 * Set of common map functions.
 */
public @Static class MapFunctions {
    public static @Mandatory <T> MapFunction<T, T> IDENTITY() {
        return o -> o;
    }
}

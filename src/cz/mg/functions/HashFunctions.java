package cz.mg.functions;

import cz.mg.annotations.classes.Static;
import cz.mg.annotations.requirement.Mandatory;

import java.util.Objects;

/**
 * Set of common hash functions.
 */
public @Static class HashFunctions {
    public static @Mandatory <T> HashFunction<T> HASH_CODE() {
        return Objects::hashCode;
    }
}

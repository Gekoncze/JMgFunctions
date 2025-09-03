package cz.mg.functions;

import cz.mg.annotations.classes.Functional;
import cz.mg.annotations.requirement.Mandatory;
import cz.mg.annotations.requirement.Optional;

/**
 * Function to check equality of two objects.
 * Returns true if given objects are equal, false otherwise.
 * By default, null objects use reference comparison.
 */
public @Functional interface EqualsFunction<T> {
    boolean equals(@Mandatory T a, @Mandatory T b);

    default boolean equalsOptional(@Optional T a, @Optional T b) {
        if (a == b) {
            return true;
        }

        if (a == null || b == null) {
            return false;
        }

        return equals(a, b);
    }
}

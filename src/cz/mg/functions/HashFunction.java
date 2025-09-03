package cz.mg.functions;

import cz.mg.annotations.classes.Functional;
import cz.mg.annotations.requirement.Mandatory;
import cz.mg.annotations.requirement.Optional;

/**
 * Function to compute hash of an object.
 * Returns hash computed for given object.
 * By default, null returns 0.
 */
public @Functional interface HashFunction<T> {
    int hash(@Mandatory T o);

    default int hashOptional(@Optional T o) {
        if (o == null) {
            return 0;
        }

        return hash(o);
    }
}

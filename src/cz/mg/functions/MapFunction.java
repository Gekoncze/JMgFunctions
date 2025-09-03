package cz.mg.functions;

import cz.mg.annotations.classes.Functional;
import cz.mg.annotations.requirement.Mandatory;
import cz.mg.annotations.requirement.Optional;

/**
 * Function to map object of source type to object of target type.
 * Returns object of target type for given source object.
 * By default, null maps to null.
 */
public @Functional interface MapFunction<S,T> {
    @Mandatory T map(@Mandatory S s);

    default @Optional T mapOptional(@Optional S s) {
        if (s == null) {
            return null;
        }

        return map(s);
    }
}

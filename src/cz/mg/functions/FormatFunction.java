package cz.mg.functions;

import cz.mg.annotations.classes.Functional;
import cz.mg.annotations.requirement.Mandatory;
import cz.mg.annotations.requirement.Optional;

/**
 * Function to convert an object to a string.
 * Returns string for given object.
 * By default, null returns "null".
 */
public @Functional interface FormatFunction<T> {
    @Mandatory String format(@Mandatory T o);

    default @Mandatory String formatOptional(@Optional T o) {
        if (o == null) {
            return "null";
        }

        return format(o);
    }
}

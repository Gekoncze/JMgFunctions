package cz.mg.functions;

import cz.mg.annotations.classes.Functional;
import cz.mg.annotations.requirement.Mandatory;
import cz.mg.annotations.requirement.Optional;

/**
 * Function to order two objects.
 * Returns:
 * <ul>
 *   <li>negative number if first object is smaller than second object</li>
 *   <li>zero if first object is equal to second object</li>
 *   <li>positive number if first object is greater than second object</li>
 * </ul>
 * By default, null is smaller than non-null object.
 */
public @Functional interface OrderFunction<T> {
    int SMALLER = -1;
    int EQUAL = 0;
    int GREATER = 1;

    int order(@Mandatory T a, @Mandatory T b);

    default int orderOptional(@Optional T a, @Optional T b) {
        if (a == b) {
            return EQUAL;
        }

        if (a == null) {
            return SMALLER;
        }

        if (b == null) {
            return GREATER;
        }

        return order(a, b);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum StarOrderField {
    STARRED_AT("STARRED_AT");

    private static final EnumUtils.ValueIndex<StarOrderField> VALUE_INDEX =
            EnumUtils.index(StarOrderField.class, StarOrderField::value);

    private final String value;

    StarOrderField(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static StarOrderField of(final String value) {
        return VALUE_INDEX.require(value, "star order field");
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum EnvironmentPinnedFilterField {
    ALL("ALL"),
    NONE("NONE"),
    ONLY("ONLY");

    private static final EnumUtils.ValueIndex<EnvironmentPinnedFilterField> VALUE_INDEX =
            EnumUtils.index(EnvironmentPinnedFilterField.class, EnvironmentPinnedFilterField::value);

    private final String value;

    EnvironmentPinnedFilterField(final String value) {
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
    public static EnvironmentPinnedFilterField of(final String value) {
        return VALUE_INDEX.require(value, "environment pinned filter field");
    }
}

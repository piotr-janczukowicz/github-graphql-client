package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PinnedEnvironmentOrderField {
    POSITION("POSITION");

    private static final EnumUtils.ValueIndex<PinnedEnvironmentOrderField> VALUE_INDEX =
            EnumUtils.index(PinnedEnvironmentOrderField.class, PinnedEnvironmentOrderField::value);

    private final String value;

    PinnedEnvironmentOrderField(final String value) {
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
    public static PinnedEnvironmentOrderField of(final String value) {
        return VALUE_INDEX.require(value, "pinned environment order field");
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ReactionOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<ReactionOrderField> VALUE_INDEX =
            EnumUtils.index(ReactionOrderField.class, ReactionOrderField::value);

    private final String value;

    ReactionOrderField(final String value) {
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
    public static ReactionOrderField of(final String value) {
        return VALUE_INDEX.require(value, "reaction order field");
    }
}

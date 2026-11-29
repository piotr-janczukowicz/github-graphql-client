package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum TeamOrderField {
    NAME("NAME");

    private static final EnumUtils.ValueIndex<TeamOrderField> VALUE_INDEX =
            EnumUtils.index(TeamOrderField.class, TeamOrderField::value);

    private final String value;

    TeamOrderField(final String value) {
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
    public static TeamOrderField of(final String value) {
        return VALUE_INDEX.require(value, "team order field");
    }
}

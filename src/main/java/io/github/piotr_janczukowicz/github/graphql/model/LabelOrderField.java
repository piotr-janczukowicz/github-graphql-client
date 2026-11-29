package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum LabelOrderField {
    CREATED_AT("CREATED_AT"),
    ISSUE_COUNT("ISSUE_COUNT"),
    NAME("NAME");

    private static final EnumUtils.ValueIndex<LabelOrderField> VALUE_INDEX =
            EnumUtils.index(LabelOrderField.class, LabelOrderField::value);

    private final String value;

    LabelOrderField(final String value) {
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
    public static LabelOrderField of(final String value) {
        return VALUE_INDEX.require(value, "label order field");
    }
}

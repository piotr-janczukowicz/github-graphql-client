package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum IssueFieldOrderField {
    CREATED_AT("CREATED_AT"),
    NAME("NAME");

    private static final EnumUtils.ValueIndex<IssueFieldOrderField> VALUE_INDEX =
            EnumUtils.index(IssueFieldOrderField.class, IssueFieldOrderField::value);

    private final String value;

    IssueFieldOrderField(final String value) {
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
    public static IssueFieldOrderField of(final String value) {
        return VALUE_INDEX.require(value, "issue field order field");
    }
}

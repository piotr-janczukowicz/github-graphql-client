package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum IssueDependencyOrderField {
    CREATED_AT("CREATED_AT"),
    DEPENDENCY_ADDED_AT("DEPENDENCY_ADDED_AT");

    private static final EnumUtils.ValueIndex<IssueDependencyOrderField> VALUE_INDEX =
            EnumUtils.index(IssueDependencyOrderField.class, IssueDependencyOrderField::value);

    private final String value;

    IssueDependencyOrderField(final String value) {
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
    public static IssueDependencyOrderField of(final String value) {
        return VALUE_INDEX.require(value, "issue dependency order field");
    }
}

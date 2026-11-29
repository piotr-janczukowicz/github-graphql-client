package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum RepositoryOrderField {
    CREATED_AT("CREATED_AT"),
    NAME("NAME"),
    PUSHED_AT("PUSHED_AT"),
    STARGAZERS("STARGAZERS"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<RepositoryOrderField> VALUE_INDEX =
            EnumUtils.index(RepositoryOrderField.class, RepositoryOrderField::value);

    private final String value;

    RepositoryOrderField(final String value) {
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
    public static RepositoryOrderField of(final String value) {
        return VALUE_INDEX.require(value, "repository order field");
    }
}

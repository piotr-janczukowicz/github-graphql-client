package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPackageOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubPackageOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubPackageOrderField.class, GitHubPackageOrderField::value);

    private final String value;

    GitHubPackageOrderField(final String value) {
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
    public static GitHubPackageOrderField of(final String value) {
        return VALUE_INDEX.require(value, "package order field");
    }
}

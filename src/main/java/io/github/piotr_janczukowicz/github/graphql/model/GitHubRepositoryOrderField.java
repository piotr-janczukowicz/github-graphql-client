package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryOrderField {
    CREATED_AT("CREATED_AT"),
    NAME("NAME"),
    PUSHED_AT("PUSHED_AT"),
    STARGAZERS("STARGAZERS"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubRepositoryOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryOrderField.class, GitHubRepositoryOrderField::value);

    private final String value;

    GitHubRepositoryOrderField(final String value) {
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
    public static GitHubRepositoryOrderField of(final String value) {
        return VALUE_INDEX.require(value, "repository order field");
    }
}

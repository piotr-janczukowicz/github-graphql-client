package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubReactionOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubReactionOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubReactionOrderField.class, GitHubReactionOrderField::value);

    private final String value;

    GitHubReactionOrderField(final String value) {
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
    public static GitHubReactionOrderField of(final String value) {
        return VALUE_INDEX.require(value, "reaction order field");
    }
}

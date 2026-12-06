package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubMannequinOrderField {
    CREATED_AT("CREATED_AT"),
    LOGIN("LOGIN");

    private static final EnumUtils.ValueIndex<GitHubMannequinOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubMannequinOrderField.class, GitHubMannequinOrderField::value);

    private final String value;

    GitHubMannequinOrderField(final String value) {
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
    public static GitHubMannequinOrderField of(final String value) {
        return VALUE_INDEX.require(value, "mannequin order field");
    }
}

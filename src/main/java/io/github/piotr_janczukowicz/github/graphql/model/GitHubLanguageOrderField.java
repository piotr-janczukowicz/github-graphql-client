package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubLanguageOrderField {
    SIZE("SIZE");

    private static final EnumUtils.ValueIndex<GitHubLanguageOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubLanguageOrderField.class, GitHubLanguageOrderField::value);

    private final String value;

    GitHubLanguageOrderField(final String value) {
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
    public static GitHubLanguageOrderField of(final String value) {
        return VALUE_INDEX.require(value, "language order field");
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubGistOrderField {
    CREATED_AT("CREATED_AT"),
    PUSHED_AT("PUSHED_AT"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubGistOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubGistOrderField.class, GitHubGistOrderField::value);

    private final String value;

    GitHubGistOrderField(final String value) {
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
    public static GitHubGistOrderField of(final String value) {
        return VALUE_INDEX.require(value, "gist order field");
    }
}

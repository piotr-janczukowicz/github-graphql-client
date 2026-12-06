package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUserStatusOrderField {
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubUserStatusOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubUserStatusOrderField.class, GitHubUserStatusOrderField::value);

    private final String value;

    GitHubUserStatusOrderField(final String value) {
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
    public static GitHubUserStatusOrderField of(final String value) {
        return VALUE_INDEX.require(value, "user status order field");
    }
}

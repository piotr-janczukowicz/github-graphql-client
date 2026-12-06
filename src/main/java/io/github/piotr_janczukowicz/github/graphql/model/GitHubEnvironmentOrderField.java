package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnvironmentOrderField {
    NAME("NAME");

    private static final EnumUtils.ValueIndex<GitHubEnvironmentOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubEnvironmentOrderField.class, GitHubEnvironmentOrderField::value);

    private final String value;

    GitHubEnvironmentOrderField(final String value) {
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
    public static GitHubEnvironmentOrderField of(final String value) {
        return VALUE_INDEX.require(value, "environment order field");
    }
}

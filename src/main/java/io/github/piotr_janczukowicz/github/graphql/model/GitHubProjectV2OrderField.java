package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2OrderField {
    CREATED_AT("CREATED_AT"),
    NUMBER("NUMBER"),
    TITLE("TITLE"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubProjectV2OrderField> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2OrderField.class, GitHubProjectV2OrderField::value);

    private final String value;

    GitHubProjectV2OrderField(final String value) {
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
    public static GitHubProjectV2OrderField of(final String value) {
        return VALUE_INDEX.require(value, "project v2 order field");
    }
}

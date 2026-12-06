package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2StatusUpdateOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubProjectV2StatusUpdateOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2StatusUpdateOrderField.class, GitHubProjectV2StatusUpdateOrderField::value);

    private final String value;

    GitHubProjectV2StatusUpdateOrderField(final String value) {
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
    public static GitHubProjectV2StatusUpdateOrderField of(final String value) {
        return VALUE_INDEX.require(value, "project v2 status update order field");
    }
}

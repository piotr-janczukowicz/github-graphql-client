package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2WorkflowsOrderField {
    CREATED_AT("CREATED_AT"),
    NAME("NAME"),
    NUMBER("NUMBER"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubProjectV2WorkflowsOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2WorkflowsOrderField.class, GitHubProjectV2WorkflowsOrderField::value);

    private final String value;

    GitHubProjectV2WorkflowsOrderField(final String value) {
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
    public static GitHubProjectV2WorkflowsOrderField of(final String value) {
        return VALUE_INDEX.require(value, "project v2 workflows order field");
    }
}

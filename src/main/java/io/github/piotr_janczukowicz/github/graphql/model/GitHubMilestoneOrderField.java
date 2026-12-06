package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubMilestoneOrderField {
    CREATED_AT("CREATED_AT"),
    DUE_DATE("DUE_DATE"),
    NUMBER("NUMBER"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubMilestoneOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubMilestoneOrderField.class, GitHubMilestoneOrderField::value);

    private final String value;

    GitHubMilestoneOrderField(final String value) {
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
    public static GitHubMilestoneOrderField of(final String value) {
        return VALUE_INDEX.require(value, "milestone order field");
    }
}

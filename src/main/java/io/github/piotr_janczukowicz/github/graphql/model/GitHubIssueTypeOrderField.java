package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueTypeOrderField {
    CREATED_AT("CREATED_AT"),
    NAME("NAME");

    private static final EnumUtils.ValueIndex<GitHubIssueTypeOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubIssueTypeOrderField.class, GitHubIssueTypeOrderField::value);

    private final String value;

    GitHubIssueTypeOrderField(final String value) {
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
    public static GitHubIssueTypeOrderField of(final String value) {
        return VALUE_INDEX.require(value, "issue type order field");
    }
}

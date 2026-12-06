package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueOrderField {
    COMMENTS("COMMENTS"),
    CREATED_AT("CREATED_AT"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubIssueOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubIssueOrderField.class, GitHubIssueOrderField::value);

    private final String value;

    GitHubIssueOrderField(final String value) {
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
    public static GitHubIssueOrderField of(final String value) {
        return VALUE_INDEX.require(value, "issue order field");
    }
}

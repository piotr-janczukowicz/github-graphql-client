package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueRelatesToOrderField {
    CREATED_AT("CREATED_AT"),
    RELATES_TO_ADDED_AT("RELATES_TO_ADDED_AT");

    private static final EnumUtils.ValueIndex<GitHubIssueRelatesToOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubIssueRelatesToOrderField.class, GitHubIssueRelatesToOrderField::value);

    private final String value;

    GitHubIssueRelatesToOrderField(final String value) {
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
    public static GitHubIssueRelatesToOrderField of(final String value) {
        return VALUE_INDEX.require(value, "issue relates to order field");
    }
}

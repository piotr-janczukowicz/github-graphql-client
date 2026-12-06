package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueFieldUpdateOperation {
    ADD("ADD"),
    CLEAR("CLEAR"),
    REMOVE("REMOVE"),
    SET("SET");

    private static final EnumUtils.ValueIndex<GitHubIssueFieldUpdateOperation> VALUE_INDEX =
            EnumUtils.index(GitHubIssueFieldUpdateOperation.class, GitHubIssueFieldUpdateOperation::value);

    private final String value;

    GitHubIssueFieldUpdateOperation(final String value) {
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
    public static GitHubIssueFieldUpdateOperation of(final String value) {
        return VALUE_INDEX.require(value, "issue field update operation");
    }
}

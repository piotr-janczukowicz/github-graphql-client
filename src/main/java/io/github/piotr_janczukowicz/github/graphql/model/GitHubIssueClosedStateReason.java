package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueClosedStateReason {
    COMPLETED("COMPLETED"),
    DUPLICATE("DUPLICATE"),
    NOT_PLANNED("NOT_PLANNED");

    private static final EnumUtils.ValueIndex<GitHubIssueClosedStateReason> VALUE_INDEX =
            EnumUtils.index(GitHubIssueClosedStateReason.class, GitHubIssueClosedStateReason::value);

    private final String value;

    GitHubIssueClosedStateReason(final String value) {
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
    public static GitHubIssueClosedStateReason of(final String value) {
        return VALUE_INDEX.require(value, "issue closed state reason");
    }
}

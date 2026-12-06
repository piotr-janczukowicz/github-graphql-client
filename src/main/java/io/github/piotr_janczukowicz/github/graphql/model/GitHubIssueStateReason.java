package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueStateReason {
    COMPLETED("COMPLETED"),
    DUPLICATE("DUPLICATE"),
    NOT_PLANNED("NOT_PLANNED"),
    REOPENED("REOPENED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubIssueStateReason> VALUE_INDEX =
            EnumUtils.index(GitHubIssueStateReason.class, GitHubIssueStateReason::value);

    private final String value;

    GitHubIssueStateReason(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubIssueStateReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDiscussionStateReason {
    DUPLICATE("DUPLICATE"),
    OUTDATED("OUTDATED"),
    REOPENED("REOPENED"),
    RESOLVED("RESOLVED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDiscussionStateReason> VALUE_INDEX =
            EnumUtils.index(GitHubDiscussionStateReason.class, GitHubDiscussionStateReason::value);

    private final String value;

    GitHubDiscussionStateReason(final String value) {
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
    public static GitHubDiscussionStateReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

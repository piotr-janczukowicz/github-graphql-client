package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDiscussionCloseReason {
    DUPLICATE("DUPLICATE"),
    OUTDATED("OUTDATED"),
    RESOLVED("RESOLVED");

    private static final EnumUtils.ValueIndex<GitHubDiscussionCloseReason> VALUE_INDEX =
            EnumUtils.index(GitHubDiscussionCloseReason.class, GitHubDiscussionCloseReason::value);

    private final String value;

    GitHubDiscussionCloseReason(final String value) {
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
    public static GitHubDiscussionCloseReason of(final String value) {
        return VALUE_INDEX.require(value, "discussion close reason");
    }
}

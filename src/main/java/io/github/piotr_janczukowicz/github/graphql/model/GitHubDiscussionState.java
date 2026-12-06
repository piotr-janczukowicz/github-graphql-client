package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDiscussionState {
    CLOSED("CLOSED"),
    OPEN("OPEN");

    private static final EnumUtils.ValueIndex<GitHubDiscussionState> VALUE_INDEX =
            EnumUtils.index(GitHubDiscussionState.class, GitHubDiscussionState::value);

    private final String value;

    GitHubDiscussionState(final String value) {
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
    public static GitHubDiscussionState of(final String value) {
        return VALUE_INDEX.require(value, "discussion state");
    }
}

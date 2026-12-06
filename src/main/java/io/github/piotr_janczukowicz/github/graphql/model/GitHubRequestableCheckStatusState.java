package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRequestableCheckStatusState {
    COMPLETED("COMPLETED"),
    IN_PROGRESS("IN_PROGRESS"),
    PENDING("PENDING"),
    QUEUED("QUEUED"),
    WAITING("WAITING");

    private static final EnumUtils.ValueIndex<GitHubRequestableCheckStatusState> VALUE_INDEX =
            EnumUtils.index(GitHubRequestableCheckStatusState.class, GitHubRequestableCheckStatusState::value);

    private final String value;

    GitHubRequestableCheckStatusState(final String value) {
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
    public static GitHubRequestableCheckStatusState of(final String value) {
        return VALUE_INDEX.require(value, "requestable check status state");
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PullRequestUpdateState {
    CLOSED("CLOSED"),
    OPEN("OPEN");

    private static final EnumUtils.ValueIndex<PullRequestUpdateState> VALUE_INDEX =
            EnumUtils.index(PullRequestUpdateState.class, PullRequestUpdateState::value);

    private final String value;

    PullRequestUpdateState(final String value) {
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
    public static PullRequestUpdateState of(final String value) {
        return VALUE_INDEX.require(value, "pull request update state");
    }
}

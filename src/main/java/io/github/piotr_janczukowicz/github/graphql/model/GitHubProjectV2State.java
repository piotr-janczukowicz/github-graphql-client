package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2State {
    CLOSED("CLOSED"),
    OPEN("OPEN");

    private static final EnumUtils.ValueIndex<GitHubProjectV2State> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2State.class, GitHubProjectV2State::value);

    private final String value;

    GitHubProjectV2State(final String value) {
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
    public static GitHubProjectV2State of(final String value) {
        return VALUE_INDEX.require(value, "project v2 state");
    }
}

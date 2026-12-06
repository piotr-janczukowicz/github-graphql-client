package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectCardState {
    CONTENT_ONLY("CONTENT_ONLY"),
    NOTE_ONLY("NOTE_ONLY"),
    REDACTED("REDACTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectCardState> VALUE_INDEX =
            EnumUtils.index(GitHubProjectCardState.class, GitHubProjectCardState::value);

    private final String value;

    GitHubProjectCardState(final String value) {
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
    public static GitHubProjectCardState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

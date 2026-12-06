package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCheckConclusionState {
    ACTION_REQUIRED("ACTION_REQUIRED"),
    CANCELLED("CANCELLED"),
    FAILURE("FAILURE"),
    NEUTRAL("NEUTRAL"),
    SKIPPED("SKIPPED"),
    STALE("STALE"),
    STARTUP_FAILURE("STARTUP_FAILURE"),
    SUCCESS("SUCCESS"),
    TIMED_OUT("TIMED_OUT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCheckConclusionState> VALUE_INDEX =
            EnumUtils.index(GitHubCheckConclusionState.class, constant -> constant.value);

    private final String value;

    GitHubCheckConclusionState(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubCheckConclusionState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

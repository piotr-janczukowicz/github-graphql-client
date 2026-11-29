package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum CheckConclusionState {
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

    private static final EnumUtils.ValueIndex<CheckConclusionState> VALUE_INDEX =
            EnumUtils.index(CheckConclusionState.class, constant -> constant.value);

    private final String value;

    CheckConclusionState(final String value) {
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
    public static CheckConclusionState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

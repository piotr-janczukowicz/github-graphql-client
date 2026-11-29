package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum MergeQueueEntryState {
    AWAITING_CHECKS("AWAITING_CHECKS"),
    LOCKED("LOCKED"),
    MERGEABLE("MERGEABLE"),
    QUEUED("QUEUED"),
    UNMERGEABLE("UNMERGEABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<MergeQueueEntryState> VALUE_INDEX =
            EnumUtils.index(MergeQueueEntryState.class, MergeQueueEntryState::value);

    private final String value;

    MergeQueueEntryState(final String value) {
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
    public static MergeQueueEntryState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

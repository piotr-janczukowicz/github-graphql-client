package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum WorkflowState {
    ACTIVE("ACTIVE"),
    DELETED("DELETED"),
    DISABLED_FORK("DISABLED_FORK"),
    DISABLED_INACTIVITY("DISABLED_INACTIVITY"),
    DISABLED_MANUALLY("DISABLED_MANUALLY"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<WorkflowState> VALUE_INDEX =
            EnumUtils.index(WorkflowState.class, WorkflowState::value);

    private final String value;

    WorkflowState(final String value) {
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
    public static WorkflowState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

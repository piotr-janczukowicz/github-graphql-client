package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum DeploymentState {
    ABANDONED("ABANDONED"),
    ACTIVE("ACTIVE"),
    DESTROYED("DESTROYED"),
    ERROR("ERROR"),
    FAILURE("FAILURE"),
    INACTIVE("INACTIVE"),
    IN_PROGRESS("IN_PROGRESS"),
    PENDING("PENDING"),
    QUEUED("QUEUED"),
    SUCCESS("SUCCESS"),
    WAITING("WAITING"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<DeploymentState> VALUE_INDEX =
            EnumUtils.index(DeploymentState.class, DeploymentState::value);

    private final String value;

    DeploymentState(final String value) {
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
    public static DeploymentState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum DeploymentReviewState {
    APPROVED("APPROVED"),
    REJECTED("REJECTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<DeploymentReviewState> VALUE_INDEX =
            EnumUtils.index(DeploymentReviewState.class, DeploymentReviewState::value);

    private final String value;

    DeploymentReviewState(final String value) {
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
    public static DeploymentReviewState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

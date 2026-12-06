package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubMigrationState {
    FAILED("FAILED"),
    FAILED_VALIDATION("FAILED_VALIDATION"),
    IN_PROGRESS("IN_PROGRESS"),
    NOT_STARTED("NOT_STARTED"),
    PENDING_VALIDATION("PENDING_VALIDATION"),
    QUEUED("QUEUED"),
    SUCCEEDED("SUCCEEDED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubMigrationState> VALUE_INDEX =
            EnumUtils.index(GitHubMigrationState.class, constant -> constant.value);

    private final String value;

    GitHubMigrationState(final String value) {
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
    public static GitHubMigrationState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

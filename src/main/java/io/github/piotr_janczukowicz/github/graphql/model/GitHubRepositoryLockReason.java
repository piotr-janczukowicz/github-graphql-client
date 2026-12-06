package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryLockReason {
    BILLING("BILLING"),
    MIGRATING("MIGRATING"),
    MOVING("MOVING"),
    RENAME("RENAME"),
    TRADE_RESTRICTION("TRADE_RESTRICTION"),
    TRANSFERRING_OWNERSHIP("TRANSFERRING_OWNERSHIP"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryLockReason> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryLockReason.class, GitHubRepositoryLockReason::value);

    private final String value;

    GitHubRepositoryLockReason(final String value) {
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
    public static GitHubRepositoryLockReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

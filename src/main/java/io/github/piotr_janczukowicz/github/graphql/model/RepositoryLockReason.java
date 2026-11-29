package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum RepositoryLockReason {
    BILLING("BILLING"),
    MIGRATING("MIGRATING"),
    MOVING("MOVING"),
    RENAME("RENAME"),
    TRADE_RESTRICTION("TRADE_RESTRICTION"),
    TRANSFERRING_OWNERSHIP("TRANSFERRING_OWNERSHIP"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<RepositoryLockReason> VALUE_INDEX =
            EnumUtils.index(RepositoryLockReason.class, RepositoryLockReason::value);

    private final String value;

    RepositoryLockReason(final String value) {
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
    public static RepositoryLockReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOauthApplicationCreateAuditEntryState {
    ACTIVE("ACTIVE"),
    PENDING_DELETION("PENDING_DELETION"),
    SUSPENDED("SUSPENDED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOauthApplicationCreateAuditEntryState> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOauthApplicationCreateAuditEntryState.class,
                    GitHubOauthApplicationCreateAuditEntryState::value);

    private final String value;

    GitHubOauthApplicationCreateAuditEntryState(final String value) {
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
    public static GitHubOauthApplicationCreateAuditEntryState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

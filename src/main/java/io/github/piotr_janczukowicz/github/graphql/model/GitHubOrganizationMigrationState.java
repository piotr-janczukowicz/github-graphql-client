package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationMigrationState {
    FAILED("FAILED"),
    FAILED_VALIDATION("FAILED_VALIDATION"),
    IN_PROGRESS("IN_PROGRESS"),
    NOT_STARTED("NOT_STARTED"),
    PENDING_VALIDATION("PENDING_VALIDATION"),
    POST_REPO_MIGRATION("POST_REPO_MIGRATION"),
    PRE_REPO_MIGRATION("PRE_REPO_MIGRATION"),
    QUEUED("QUEUED"),
    REPO_MIGRATION("REPO_MIGRATION"),
    SUCCEEDED("SUCCEEDED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrganizationMigrationState> VALUE_INDEX =
            EnumUtils.index(GitHubOrganizationMigrationState.class, GitHubOrganizationMigrationState::value);

    private final String value;

    GitHubOrganizationMigrationState(final String value) {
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
    public static GitHubOrganizationMigrationState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

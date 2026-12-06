package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCopilotCodeReviewRequestReason {
    ACTOR_INELIGIBLE("ACTOR_INELIGIBLE"),
    APP_NOT_INSTALLED("APP_NOT_INSTALLED"),
    LICENSED_ORGANIZATION_UNAVAILABLE("LICENSED_ORGANIZATION_UNAVAILABLE"),
    NO_QUOTA_REMAINING("NO_QUOTA_REMAINING"),
    REPOSITORY_INELIGIBLE("REPOSITORY_INELIGIBLE"),
    REQUEST_CONFLICT("REQUEST_CONFLICT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCopilotCodeReviewRequestReason> VALUE_INDEX =
            EnumUtils.index(GitHubCopilotCodeReviewRequestReason.class, GitHubCopilotCodeReviewRequestReason::value);

    private final String value;

    GitHubCopilotCodeReviewRequestReason(final String value) {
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
    public static GitHubCopilotCodeReviewRequestReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

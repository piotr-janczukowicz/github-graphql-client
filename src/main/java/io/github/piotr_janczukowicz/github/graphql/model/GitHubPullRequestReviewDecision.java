package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPullRequestReviewDecision {
    APPROVED("APPROVED"),
    CHANGES_REQUESTED("CHANGES_REQUESTED"),
    REVIEW_REQUIRED("REVIEW_REQUIRED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPullRequestReviewDecision> VALUE_INDEX =
            EnumUtils.index(GitHubPullRequestReviewDecision.class, GitHubPullRequestReviewDecision::value);

    private final String value;

    GitHubPullRequestReviewDecision(final String value) {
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
    public static GitHubPullRequestReviewDecision of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

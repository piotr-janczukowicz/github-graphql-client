package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCopilotCodeReviewRunnerConfiguredBy {
    CODE_REVIEW("CODE_REVIEW"),
    CODING_AGENT("CODING_AGENT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCopilotCodeReviewRunnerConfiguredBy> VALUE_INDEX = EnumUtils.index(
            GitHubCopilotCodeReviewRunnerConfiguredBy.class, GitHubCopilotCodeReviewRunnerConfiguredBy::value);

    private final String value;

    GitHubCopilotCodeReviewRunnerConfiguredBy(final String value) {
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
    public static GitHubCopilotCodeReviewRunnerConfiguredBy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCopilotCodeReviewSourceScope {
    ENTERPRISE("ENTERPRISE"),
    ORGANIZATION("ORGANIZATION"),
    PLUGIN("PLUGIN"),
    REPOSITORY("REPOSITORY"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCopilotCodeReviewSourceScope> VALUE_INDEX =
            EnumUtils.index(GitHubCopilotCodeReviewSourceScope.class, GitHubCopilotCodeReviewSourceScope::value);

    private final String value;

    GitHubCopilotCodeReviewSourceScope(final String value) {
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
    public static GitHubCopilotCodeReviewSourceScope of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}

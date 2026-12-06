package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryContributionType {
    COMMIT("COMMIT"),
    ISSUE("ISSUE"),
    PULL_REQUEST("PULL_REQUEST"),
    PULL_REQUEST_REVIEW("PULL_REQUEST_REVIEW"),
    REPOSITORY("REPOSITORY");

    private static final EnumUtils.ValueIndex<GitHubRepositoryContributionType> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryContributionType.class, GitHubRepositoryContributionType::value);

    private final String value;

    GitHubRepositoryContributionType(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitHubRepositoryContributionType of(final String value) {
        return VALUE_INDEX.require(value, "repository contribution type");
    }
}

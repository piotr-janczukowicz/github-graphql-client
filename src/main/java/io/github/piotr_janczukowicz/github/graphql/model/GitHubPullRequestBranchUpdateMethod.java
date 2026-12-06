package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPullRequestBranchUpdateMethod {
    MERGE("MERGE"),
    REBASE("REBASE");

    private static final EnumUtils.ValueIndex<GitHubPullRequestBranchUpdateMethod> VALUE_INDEX =
            EnumUtils.index(GitHubPullRequestBranchUpdateMethod.class, GitHubPullRequestBranchUpdateMethod::value);

    private final String value;

    GitHubPullRequestBranchUpdateMethod(final String value) {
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
    public static GitHubPullRequestBranchUpdateMethod of(final String value) {
        return VALUE_INDEX.require(value, "pull request branch update method");
    }
}

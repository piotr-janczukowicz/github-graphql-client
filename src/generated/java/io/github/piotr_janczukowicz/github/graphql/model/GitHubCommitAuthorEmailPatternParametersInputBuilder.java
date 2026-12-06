package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitAuthorEmailPatternParametersInputBuilder {

    private String name;
    private Boolean negate;
    private String operator;
    private String pattern;

    private GitHubCommitAuthorEmailPatternParametersInputBuilder() {}

    public static GitHubCommitAuthorEmailPatternParametersInputBuilder builder() {
        return new GitHubCommitAuthorEmailPatternParametersInputBuilder();
    }

    public static GitHubCommitAuthorEmailPatternParametersInputBuilder builder(final GitHubCommitAuthorEmailPatternParametersInput from) {
        return new GitHubCommitAuthorEmailPatternParametersInputBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubCommitAuthorEmailPatternParametersInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCommitAuthorEmailPatternParametersInputBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubCommitAuthorEmailPatternParametersInputBuilder operator(final String operator) {
        this.operator = operator;
        return this;
    }

    public GitHubCommitAuthorEmailPatternParametersInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubCommitAuthorEmailPatternParametersInput build() {
        return new GitHubCommitAuthorEmailPatternParametersInput(name, negate, operator, pattern);
    }
}

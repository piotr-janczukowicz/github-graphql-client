package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitMessagePatternParametersInputBuilder {

    private String name;
    private Boolean negate;
    private String operator;
    private String pattern;

    private GitHubCommitMessagePatternParametersInputBuilder() {}

    public static GitHubCommitMessagePatternParametersInputBuilder builder() {
        return new GitHubCommitMessagePatternParametersInputBuilder();
    }

    public static GitHubCommitMessagePatternParametersInputBuilder builder(final GitHubCommitMessagePatternParametersInput from) {
        return new GitHubCommitMessagePatternParametersInputBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubCommitMessagePatternParametersInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCommitMessagePatternParametersInputBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubCommitMessagePatternParametersInputBuilder operator(final String operator) {
        this.operator = operator;
        return this;
    }

    public GitHubCommitMessagePatternParametersInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubCommitMessagePatternParametersInput build() {
        return new GitHubCommitMessagePatternParametersInput(name, negate, operator, pattern);
    }
}

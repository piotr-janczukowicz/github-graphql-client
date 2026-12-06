package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchNamePatternParametersInputBuilder {

    private String name;
    private Boolean negate;
    private String operator;
    private String pattern;

    private GitHubBranchNamePatternParametersInputBuilder() {}

    public static GitHubBranchNamePatternParametersInputBuilder builder() {
        return new GitHubBranchNamePatternParametersInputBuilder();
    }

    public static GitHubBranchNamePatternParametersInputBuilder builder(final GitHubBranchNamePatternParametersInput from) {
        return new GitHubBranchNamePatternParametersInputBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubBranchNamePatternParametersInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBranchNamePatternParametersInputBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubBranchNamePatternParametersInputBuilder operator(final String operator) {
        this.operator = operator;
        return this;
    }

    public GitHubBranchNamePatternParametersInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubBranchNamePatternParametersInput build() {
        return new GitHubBranchNamePatternParametersInput(name, negate, operator, pattern);
    }
}

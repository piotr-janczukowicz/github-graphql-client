package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitterEmailPatternParametersInputBuilder {

    private String name;
    private Boolean negate;
    private String operator;
    private String pattern;

    private GitHubCommitterEmailPatternParametersInputBuilder() {}

    public static GitHubCommitterEmailPatternParametersInputBuilder builder() {
        return new GitHubCommitterEmailPatternParametersInputBuilder();
    }

    public static GitHubCommitterEmailPatternParametersInputBuilder builder(final GitHubCommitterEmailPatternParametersInput from) {
        return new GitHubCommitterEmailPatternParametersInputBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubCommitterEmailPatternParametersInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCommitterEmailPatternParametersInputBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubCommitterEmailPatternParametersInputBuilder operator(final String operator) {
        this.operator = operator;
        return this;
    }

    public GitHubCommitterEmailPatternParametersInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubCommitterEmailPatternParametersInput build() {
        return new GitHubCommitterEmailPatternParametersInput(name, negate, operator, pattern);
    }
}

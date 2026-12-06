package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTagNamePatternParametersInputBuilder {

    private String name;
    private Boolean negate;
    private String operator;
    private String pattern;

    private GitHubTagNamePatternParametersInputBuilder() {}

    public static GitHubTagNamePatternParametersInputBuilder builder() {
        return new GitHubTagNamePatternParametersInputBuilder();
    }

    public static GitHubTagNamePatternParametersInputBuilder builder(final GitHubTagNamePatternParametersInput from) {
        return new GitHubTagNamePatternParametersInputBuilder()
                .name(from.name())
                .negate(from.negate())
                .operator(from.operator())
                .pattern(from.pattern());
    }

    public GitHubTagNamePatternParametersInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTagNamePatternParametersInputBuilder negate(final Boolean negate) {
        this.negate = negate;
        return this;
    }

    public GitHubTagNamePatternParametersInputBuilder operator(final String operator) {
        this.operator = operator;
        return this;
    }

    public GitHubTagNamePatternParametersInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubTagNamePatternParametersInput build() {
        return new GitHubTagNamePatternParametersInput(name, negate, operator, pattern);
    }
}

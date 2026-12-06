package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeQualityParametersInputBuilder {

    private GitHubCodeQualitySeverity severity;

    private GitHubCodeQualityParametersInputBuilder() {}

    public static GitHubCodeQualityParametersInputBuilder builder() {
        return new GitHubCodeQualityParametersInputBuilder();
    }

    public static GitHubCodeQualityParametersInputBuilder builder(final GitHubCodeQualityParametersInput from) {
        return new GitHubCodeQualityParametersInputBuilder()
                .severity(from.severity());
    }

    public GitHubCodeQualityParametersInputBuilder severity(final GitHubCodeQualitySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubCodeQualityParametersInput build() {
        return new GitHubCodeQualityParametersInput(severity);
    }
}

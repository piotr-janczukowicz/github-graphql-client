package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeCoverageParametersInputBuilder {

    private Double maxCoverageDrop;
    private Double minimumCoverage;

    private GitHubCodeCoverageParametersInputBuilder() {}

    public static GitHubCodeCoverageParametersInputBuilder builder() {
        return new GitHubCodeCoverageParametersInputBuilder();
    }

    public static GitHubCodeCoverageParametersInputBuilder builder(final GitHubCodeCoverageParametersInput from) {
        return new GitHubCodeCoverageParametersInputBuilder()
                .maxCoverageDrop(from.maxCoverageDrop())
                .minimumCoverage(from.minimumCoverage());
    }

    public GitHubCodeCoverageParametersInputBuilder maxCoverageDrop(final Double maxCoverageDrop) {
        this.maxCoverageDrop = maxCoverageDrop;
        return this;
    }

    public GitHubCodeCoverageParametersInputBuilder minimumCoverage(final Double minimumCoverage) {
        this.minimumCoverage = minimumCoverage;
        return this;
    }

    public GitHubCodeCoverageParametersInput build() {
        return new GitHubCodeCoverageParametersInput(maxCoverageDrop, minimumCoverage);
    }
}

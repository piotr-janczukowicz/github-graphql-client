package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMaxFilePathLengthParametersInputBuilder {

    private Integer maxFilePathLength;

    private GitHubMaxFilePathLengthParametersInputBuilder() {}

    public static GitHubMaxFilePathLengthParametersInputBuilder builder() {
        return new GitHubMaxFilePathLengthParametersInputBuilder();
    }

    public static GitHubMaxFilePathLengthParametersInputBuilder builder(final GitHubMaxFilePathLengthParametersInput from) {
        return new GitHubMaxFilePathLengthParametersInputBuilder()
                .maxFilePathLength(from.maxFilePathLength());
    }

    public GitHubMaxFilePathLengthParametersInputBuilder maxFilePathLength(final Integer maxFilePathLength) {
        this.maxFilePathLength = maxFilePathLength;
        return this;
    }

    public GitHubMaxFilePathLengthParametersInput build() {
        return new GitHubMaxFilePathLengthParametersInput(maxFilePathLength);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateParametersInputBuilder {

    private Boolean updateAllowsFetchAndMerge;

    private GitHubUpdateParametersInputBuilder() {}

    public static GitHubUpdateParametersInputBuilder builder() {
        return new GitHubUpdateParametersInputBuilder();
    }

    public static GitHubUpdateParametersInputBuilder builder(final GitHubUpdateParametersInput from) {
        return new GitHubUpdateParametersInputBuilder()
                .updateAllowsFetchAndMerge(from.updateAllowsFetchAndMerge());
    }

    public GitHubUpdateParametersInputBuilder updateAllowsFetchAndMerge(final Boolean updateAllowsFetchAndMerge) {
        this.updateAllowsFetchAndMerge = updateAllowsFetchAndMerge;
        return this;
    }

    public GitHubUpdateParametersInput build() {
        return new GitHubUpdateParametersInput(updateAllowsFetchAndMerge);
    }
}

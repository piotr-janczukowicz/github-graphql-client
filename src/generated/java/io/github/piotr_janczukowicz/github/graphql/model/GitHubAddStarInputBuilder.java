package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddStarInputBuilder {

    private String clientMutationId;
    private String starrableId;

    private GitHubAddStarInputBuilder() {}

    public static GitHubAddStarInputBuilder builder() {
        return new GitHubAddStarInputBuilder();
    }

    public static GitHubAddStarInputBuilder builder(final GitHubAddStarInput from) {
        return new GitHubAddStarInputBuilder()
                .clientMutationId(from.clientMutationId())
                .starrableId(from.starrableId());
    }

    public GitHubAddStarInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddStarInputBuilder starrableId(final String starrableId) {
        this.starrableId = starrableId;
        return this;
    }

    public GitHubAddStarInput build() {
        return new GitHubAddStarInput(clientMutationId, starrableId);
    }
}

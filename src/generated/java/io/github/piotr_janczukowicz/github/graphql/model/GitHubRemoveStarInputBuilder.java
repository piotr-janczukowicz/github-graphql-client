package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveStarInputBuilder {

    private String clientMutationId;
    private String starrableId;

    private GitHubRemoveStarInputBuilder() {}

    public static GitHubRemoveStarInputBuilder builder() {
        return new GitHubRemoveStarInputBuilder();
    }

    public static GitHubRemoveStarInputBuilder builder(final GitHubRemoveStarInput from) {
        return new GitHubRemoveStarInputBuilder()
                .clientMutationId(from.clientMutationId())
                .starrableId(from.starrableId());
    }

    public GitHubRemoveStarInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveStarInputBuilder starrableId(final String starrableId) {
        this.starrableId = starrableId;
        return this;
    }

    public GitHubRemoveStarInput build() {
        return new GitHubRemoveStarInput(clientMutationId, starrableId);
    }
}

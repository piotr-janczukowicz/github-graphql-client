package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectCardInputBuilder {

    private String cardId;
    private String clientMutationId;

    private GitHubDeleteProjectCardInputBuilder() {}

    public static GitHubDeleteProjectCardInputBuilder builder() {
        return new GitHubDeleteProjectCardInputBuilder();
    }

    public static GitHubDeleteProjectCardInputBuilder builder(final GitHubDeleteProjectCardInput from) {
        return new GitHubDeleteProjectCardInputBuilder()
                .cardId(from.cardId())
                .clientMutationId(from.clientMutationId());
    }

    public GitHubDeleteProjectCardInputBuilder cardId(final String cardId) {
        this.cardId = cardId;
        return this;
    }

    public GitHubDeleteProjectCardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectCardInput build() {
        return new GitHubDeleteProjectCardInput(cardId, clientMutationId);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteRepositoryCustomPropertyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteRepositoryCustomPropertyInputBuilder() {}

    public static GitHubDeleteRepositoryCustomPropertyInputBuilder builder() {
        return new GitHubDeleteRepositoryCustomPropertyInputBuilder();
    }

    public static GitHubDeleteRepositoryCustomPropertyInputBuilder builder(final GitHubDeleteRepositoryCustomPropertyInput from) {
        return new GitHubDeleteRepositoryCustomPropertyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteRepositoryCustomPropertyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteRepositoryCustomPropertyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteRepositoryCustomPropertyInput build() {
        return new GitHubDeleteRepositoryCustomPropertyInput(clientMutationId, id);
    }
}

package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteVerifiableDomainInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteVerifiableDomainInputBuilder() {}

    public static GitHubDeleteVerifiableDomainInputBuilder builder() {
        return new GitHubDeleteVerifiableDomainInputBuilder();
    }

    public static GitHubDeleteVerifiableDomainInputBuilder builder(final GitHubDeleteVerifiableDomainInput from) {
        return new GitHubDeleteVerifiableDomainInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteVerifiableDomainInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteVerifiableDomainInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteVerifiableDomainInput build() {
        return new GitHubDeleteVerifiableDomainInput(clientMutationId, id);
    }
}

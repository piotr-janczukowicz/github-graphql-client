package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubVerifyVerifiableDomainInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubVerifyVerifiableDomainInputBuilder() {}

    public static GitHubVerifyVerifiableDomainInputBuilder builder() {
        return new GitHubVerifyVerifiableDomainInputBuilder();
    }

    public static GitHubVerifyVerifiableDomainInputBuilder builder(final GitHubVerifyVerifiableDomainInput from) {
        return new GitHubVerifyVerifiableDomainInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubVerifyVerifiableDomainInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubVerifyVerifiableDomainInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubVerifyVerifiableDomainInput build() {
        return new GitHubVerifyVerifiableDomainInput(clientMutationId, id);
    }
}

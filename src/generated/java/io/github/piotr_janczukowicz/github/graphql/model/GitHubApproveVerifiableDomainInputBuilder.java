package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubApproveVerifiableDomainInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubApproveVerifiableDomainInputBuilder() {}

    public static GitHubApproveVerifiableDomainInputBuilder builder() {
        return new GitHubApproveVerifiableDomainInputBuilder();
    }

    public static GitHubApproveVerifiableDomainInputBuilder builder(final GitHubApproveVerifiableDomainInput from) {
        return new GitHubApproveVerifiableDomainInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubApproveVerifiableDomainInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubApproveVerifiableDomainInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubApproveVerifiableDomainInput build() {
        return new GitHubApproveVerifiableDomainInput(clientMutationId, id);
    }
}

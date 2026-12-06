package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRegenerateVerifiableDomainTokenInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubRegenerateVerifiableDomainTokenInputBuilder() {}

    public static GitHubRegenerateVerifiableDomainTokenInputBuilder builder() {
        return new GitHubRegenerateVerifiableDomainTokenInputBuilder();
    }

    public static GitHubRegenerateVerifiableDomainTokenInputBuilder builder(final GitHubRegenerateVerifiableDomainTokenInput from) {
        return new GitHubRegenerateVerifiableDomainTokenInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubRegenerateVerifiableDomainTokenInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRegenerateVerifiableDomainTokenInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubRegenerateVerifiableDomainTokenInput build() {
        return new GitHubRegenerateVerifiableDomainTokenInput(clientMutationId, id);
    }
}

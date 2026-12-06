package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddVerifiableDomainInputBuilder {

    private String clientMutationId;
    private String domain;
    private String ownerId;

    private GitHubAddVerifiableDomainInputBuilder() {}

    public static GitHubAddVerifiableDomainInputBuilder builder() {
        return new GitHubAddVerifiableDomainInputBuilder();
    }

    public static GitHubAddVerifiableDomainInputBuilder builder(final GitHubAddVerifiableDomainInput from) {
        return new GitHubAddVerifiableDomainInputBuilder()
                .clientMutationId(from.clientMutationId())
                .domain(from.domain())
                .ownerId(from.ownerId());
    }

    public GitHubAddVerifiableDomainInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddVerifiableDomainInputBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubAddVerifiableDomainInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubAddVerifiableDomainInput build() {
        return new GitHubAddVerifiableDomainInput(clientMutationId, domain, ownerId);
    }
}

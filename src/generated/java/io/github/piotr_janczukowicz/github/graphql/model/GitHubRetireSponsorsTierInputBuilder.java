package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRetireSponsorsTierInputBuilder {

    private String clientMutationId;
    private String tierId;

    private GitHubRetireSponsorsTierInputBuilder() {}

    public static GitHubRetireSponsorsTierInputBuilder builder() {
        return new GitHubRetireSponsorsTierInputBuilder();
    }

    public static GitHubRetireSponsorsTierInputBuilder builder(final GitHubRetireSponsorsTierInput from) {
        return new GitHubRetireSponsorsTierInputBuilder()
                .clientMutationId(from.clientMutationId())
                .tierId(from.tierId());
    }

    public GitHubRetireSponsorsTierInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRetireSponsorsTierInputBuilder tierId(final String tierId) {
        this.tierId = tierId;
        return this;
    }

    public GitHubRetireSponsorsTierInput build() {
        return new GitHubRetireSponsorsTierInput(clientMutationId, tierId);
    }
}

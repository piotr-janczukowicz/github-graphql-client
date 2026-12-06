package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublishSponsorsTierInputBuilder {

    private String clientMutationId;
    private String tierId;

    private GitHubPublishSponsorsTierInputBuilder() {}

    public static GitHubPublishSponsorsTierInputBuilder builder() {
        return new GitHubPublishSponsorsTierInputBuilder();
    }

    public static GitHubPublishSponsorsTierInputBuilder builder(final GitHubPublishSponsorsTierInput from) {
        return new GitHubPublishSponsorsTierInputBuilder()
                .clientMutationId(from.clientMutationId())
                .tierId(from.tierId());
    }

    public GitHubPublishSponsorsTierInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubPublishSponsorsTierInputBuilder tierId(final String tierId) {
        this.tierId = tierId;
        return this;
    }

    public GitHubPublishSponsorsTierInput build() {
        return new GitHubPublishSponsorsTierInput(clientMutationId, tierId);
    }
}

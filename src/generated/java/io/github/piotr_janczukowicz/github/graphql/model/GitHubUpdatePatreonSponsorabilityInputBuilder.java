package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePatreonSponsorabilityInputBuilder {

    private String clientMutationId;
    private Boolean enablePatreonSponsorships;
    private String sponsorableLogin;

    private GitHubUpdatePatreonSponsorabilityInputBuilder() {}

    public static GitHubUpdatePatreonSponsorabilityInputBuilder builder() {
        return new GitHubUpdatePatreonSponsorabilityInputBuilder();
    }

    public static GitHubUpdatePatreonSponsorabilityInputBuilder builder(final GitHubUpdatePatreonSponsorabilityInput from) {
        return new GitHubUpdatePatreonSponsorabilityInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enablePatreonSponsorships(from.enablePatreonSponsorships())
                .sponsorableLogin(from.sponsorableLogin());
    }

    public GitHubUpdatePatreonSponsorabilityInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdatePatreonSponsorabilityInputBuilder enablePatreonSponsorships(final Boolean enablePatreonSponsorships) {
        this.enablePatreonSponsorships = enablePatreonSponsorships;
        return this;
    }

    public GitHubUpdatePatreonSponsorabilityInputBuilder sponsorableLogin(final String sponsorableLogin) {
        this.sponsorableLogin = sponsorableLogin;
        return this;
    }

    public GitHubUpdatePatreonSponsorabilityInput build() {
        return new GitHubUpdatePatreonSponsorabilityInput(clientMutationId, enablePatreonSponsorships, sponsorableLogin);
    }
}

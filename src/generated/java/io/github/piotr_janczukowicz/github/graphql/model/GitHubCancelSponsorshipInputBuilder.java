package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelSponsorshipInputBuilder {

    private String clientMutationId;
    private String sponsorId;
    private String sponsorLogin;
    private String sponsorableId;
    private String sponsorableLogin;

    private GitHubCancelSponsorshipInputBuilder() {}

    public static GitHubCancelSponsorshipInputBuilder builder() {
        return new GitHubCancelSponsorshipInputBuilder();
    }

    public static GitHubCancelSponsorshipInputBuilder builder(final GitHubCancelSponsorshipInput from) {
        return new GitHubCancelSponsorshipInputBuilder()
                .clientMutationId(from.clientMutationId())
                .sponsorId(from.sponsorId())
                .sponsorLogin(from.sponsorLogin())
                .sponsorableId(from.sponsorableId())
                .sponsorableLogin(from.sponsorableLogin());
    }

    public GitHubCancelSponsorshipInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCancelSponsorshipInputBuilder sponsorId(final String sponsorId) {
        this.sponsorId = sponsorId;
        return this;
    }

    public GitHubCancelSponsorshipInputBuilder sponsorLogin(final String sponsorLogin) {
        this.sponsorLogin = sponsorLogin;
        return this;
    }

    public GitHubCancelSponsorshipInputBuilder sponsorableId(final String sponsorableId) {
        this.sponsorableId = sponsorableId;
        return this;
    }

    public GitHubCancelSponsorshipInputBuilder sponsorableLogin(final String sponsorableLogin) {
        this.sponsorableLogin = sponsorableLogin;
        return this;
    }

    public GitHubCancelSponsorshipInput build() {
        return new GitHubCancelSponsorshipInput(clientMutationId, sponsorId, sponsorLogin, sponsorableId, sponsorableLogin);
    }
}
